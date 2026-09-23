
const tokenInput = document.getElementById("token");
const testBtn = document.getElementById("testBtn");
const clearBtn = document.getElementById("clearBtn");
const pushBtn = document.getElementById("pushBtn");

const statusBox = document.getElementById("status");
const submissionInfo = document.getElementById("submissionInfo");

const historySearch = document.getElementById("historySearch");
const historyList = document.getElementById("historyList");
const historyCount = document.getElementById("historyCount");

function showStatus(message, color = "#cbd5e1") {
    statusBox.textContent = message;
    statusBox.style.color = color;
}

async function loadHistory() {
    const data = await chrome.storage.local.get([
        "syncedSubmissions"
    ]);

    const history = data.syncedSubmissions || [];

    historyCount.textContent = history.length;

    renderHistory(history);
}

function renderHistory(history) {
    const query = historySearch.value
        .trim()
        .toLowerCase();

    const filtered = history.filter(item => {
        const searchable = [
            item.problemSlug,
            item.language,
            item.path,
            item.status
        ].join(" ").toLowerCase();

        return searchable.includes(query);
    });

    historyList.replaceChildren();

    if (filtered.length === 0) {
        const empty = document.createElement("div");
        empty.id = "historyEmpty";

        empty.textContent = history.length === 0
            ? "No successful syncs yet. Solve and submit a problem!"
            : "No matching submissions found.";

        historyList.appendChild(empty);
        return;
    }

    filtered.forEach(item => {
        const card = document.createElement("div");
        card.className = "history-item";

        const title = document.createElement("strong");
        title.textContent = item.problemSlug;

        const meta = document.createElement("div");
        meta.className = "history-meta";

        const date = item.syncedAt
            ? new Date(item.syncedAt).toLocaleString()
            : "Unknown date";

        meta.textContent = `${item.language} · ${date}`;

        const path = document.createElement("div");
        path.className = "history-meta";
        path.textContent = item.path;

        const status = document.createElement("div");
        status.className = "history-success";
        status.textContent = "✓ Synced to GitHub";

        card.append(title, meta, path, status);

        if (item.commitUrl) {
            const link = document.createElement("a");

            link.href = item.commitUrl;
            link.textContent = "View GitHub commit ↗";
            link.target = "_blank";
            link.rel = "noopener noreferrer";

            card.appendChild(link);
        }

        historyList.appendChild(card);
    });
}

async function refreshPopup() {
    const data = await chrome.storage.local.get([
        "githubToken",
        "githubOwner",
        "githubRepo",
        "pendingSubmission"
    ]);

    if (data.githubToken) {
        showStatus(
            `🔐 GitHub token saved\n${data.githubOwner}/${data.githubRepo}`,
            "#86efac"
        );
    } else {
        showStatus("No GitHub token saved yet.");
    }

    const submission = data.pendingSubmission;

    if (submission) {
        submissionInfo.textContent =
            `${submission.problemSlug} · ${submission.language} · ${submission.status}`;

        pushBtn.disabled = false;
    } else {
        submissionInfo.textContent =
            "No submission detected yet. Open an Accepted submission page.";

        pushBtn.disabled = true;
    }
}

// Test GitHub connection.
testBtn.addEventListener("click", async () => {
    const token = tokenInput.value.trim();

    if (!token) {
        showStatus("Please paste your GitHub token.", "#f87171");
        return;
    }

    testBtn.disabled = true;
    showStatus("Connecting to GitHub...");

    try {
        const result = await chrome.runtime.sendMessage({
            type: "TEST_GITHUB_CONNECTION",
            token
        });

        if (result?.success) {
            showStatus(
                `✅ Connected!\nRepository: ${result.repo}\nBranch: ${result.branch}\nPush access: ${result.canPush === true ? "Confirmed" : "Not confirmed"}`,
                "#86efac"
            );

            tokenInput.value = "";
        } else {
            showStatus(
                `❌ ${result?.error || "Connection failed."}`,
                "#f87171"
            );
        }
    } catch {
        showStatus(
            "Could not contact the background worker.",
            "#f87171"
        );
    } finally {
        testBtn.disabled = false;
    }
});

// Manually push the latest accepted submission.
pushBtn.addEventListener("click", async () => {
    pushBtn.disabled = true;
    showStatus("👹 Pushing solution to GitHub...");

    try {
        const result = await chrome.runtime.sendMessage({
            type: "PUSH_LATEST_SUBMISSION"
        });

        if (result?.success) {
            const message = result.alreadyPushed
                ? "ℹ️ This submission was already pushed."
                : `✅ ${result.message}\nFile: ${result.path}`;

            showStatus(
                result.commitUrl
                    ? `${message}\nCommit: ${result.commitUrl}`
                    : message,
                "#86efac"
            );
        } else {
            showStatus(
                `❌ ${result?.error || "Push failed."}`,
                "#f87171"
            );
        }

        await loadHistory();
    } catch {
        showStatus(
            "Could not contact the background worker.",
            "#f87171"
        );
    } finally {
        pushBtn.disabled = false;
    }
});

// Forget the saved GitHub token.
clearBtn.addEventListener("click", async () => {
    await chrome.storage.local.remove([
        "githubToken",
        "githubOwner",
        "githubRepo"
    ]);

    tokenInput.value = "";
    showStatus("Saved token removed.");
});

// Search history.
historySearch.addEventListener("input", async () => {
    const data = await chrome.storage.local.get([
        "syncedSubmissions"
    ]);

    renderHistory(data.syncedSubmissions || []);
});

// 🔥 LIVE UPDATE: Refresh when background.js changes storage.
chrome.storage.onChanged.addListener((changes, areaName) => {
    if (areaName !== "local") return;

    if (changes.syncedSubmissions) {
        loadHistory();
    }

    if (
        changes.pendingSubmission ||
        changes.githubToken ||
        changes.githubOwner ||
        changes.githubRepo
    ) {
        refreshPopup();
    }
});

// Initial load.
refreshPopup();
loadHistory();