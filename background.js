
const GITHUB_OWNER = "pranithaa-p";
const GITHUB_REPO = "dsa";
const GITHUB_BRANCH = "main";

const inFlightSubmissions = new Set();

chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
    if (!message?.type) return false;

    if (message.type === "TEST_GITHUB_CONNECTION") {
        testGitHubConnection(message.token)
            .then(sendResponse)
            .catch(() => sendResponse({
                success: false,
                error: "Unexpected connection error."
            }));

        return true;
    }

    if (message.type === "PUSH_LATEST_SUBMISSION") {
        pushLatestSubmission()
            .then(sendResponse)
            .catch(() => sendResponse({
                success: false,
                error: "Unexpected GitHub push error."
            }));

        return true;
    }

    if (message.type === "AUTO_PUSH_SUBMISSION") {
        autoPushSubmission(message.submission)
            .then(sendResponse)
            .catch(() => sendResponse({
                success: false,
                error: "Automatic GitHub push failed."
            }));

        return true;
    }

    return false;
});

async function testGitHubConnection(token) {
    if (!token?.trim()) {
        return {
            success: false,
            error: "Please enter your GitHub token."
        };
    }

    try {
        const response = await fetch(
            `https://api.github.com/repos/${GITHUB_OWNER}/${GITHUB_REPO}`,
            {
                headers: {
                    Accept: "application/vnd.github+json",
                    Authorization: `Bearer ${token.trim()}`,
                    "X-GitHub-Api-Version": "2022-11-28"
                }
            }
        );

        if (!response.ok) {
            return {
                success: false,
                error: `GitHub returned HTTP ${response.status}.`
            };
        }

        const repo = await response.json();

        await chrome.storage.local.set({
            githubToken: token.trim(),
            githubOwner: GITHUB_OWNER,
            githubRepo: GITHUB_REPO
        });

        return {
            success: true,
            repo: repo.full_name,
            branch: repo.default_branch,
            canPush: repo.permissions?.push ?? null
        };
    } catch {
        return {
            success: false,
            error: "Could not reach GitHub. Check your internet."
        };
    }
}

// Correctly encode UTF-8 source code for GitHub.
function encodeBase64(text) {
    const bytes = new TextEncoder().encode(text);
    let binary = "";

    for (const byte of bytes) {
        binary += String.fromCharCode(byte);
    }

    return btoa(binary);
}

function getFileExtension(language) {
    if (!language) return null;

    const normalized = language
        .toLowerCase()
        .replace(/[\s._-]/g, "");

    const extensions = {
        java: "java",
        python: "py",
        python3: "py",
        python3lang: "py",
        cpp: "cpp",
        "c++": "cpp",
        c: "c",
        csharp: "cs",
        "c#": "cs",
        javascript: "js",
        typescript: "ts",
        go: "go",
        golang: "go",
        rust: "rs",
        kotlin: "kt",
        swift: "swift",
        ruby: "rb",
        php: "php",
        scala: "scala",
        mysql: "sql",
        mssql: "sql",
        oraclesql: "sql",
        postgresql: "sql"
    };

    return extensions[normalized] || null;
}

async function autoPushSubmission(submission) {
    if (!submission || submission.status !== "Accepted") {
        return {
            success: false,
            error: "Submission is not Accepted."
        };
    }

    const id = String(submission.submissionId || "");

    if (!id) {
        return {
            success: false,
            error: "Missing submission ID."
        };
    }

    if (inFlightSubmissions.has(id)) {
        return {
            success: true,
            alreadyPushed: true,
            message: "Submission is already being synced."
        };
    }

    inFlightSubmissions.add(id);

    try {
        return await pushLatestSubmission(submission);
    } finally {
        inFlightSubmissions.delete(id);
    }
}

async function pushLatestSubmission(submissionOverride = null) {
    const saved = await chrome.storage.local.get([
        "githubToken",
        "pendingSubmission",
        "syncedSubmissions"
    ]);

    const token = saved.githubToken;
    const submission = submissionOverride || saved.pendingSubmission;

    if (!token) {
        return {
            success: false,
            error: "Connect GitHub first using the popup."
        };
    }

    if (!submission?.code || !submission?.problemSlug) {
        return {
            success: false,
            error: "No extracted submission found."
        };
    }

    if (submission.status !== "Accepted") {
        return {
            success: false,
            error: "Only Accepted submissions can be pushed."
        };
    }

    const submissionId = String(submission.submissionId || "");

    if (!submissionId) {
        return {
            success: false,
            error: "Missing submission ID."
        };
    }

    const history = saved.syncedSubmissions || [];

    // Do not push a submission already recorded as synced.
    const alreadySynced = history.some(
        item => String(item.submissionId) === submissionId
    );

    if (alreadySynced) {
        return {
            success: true,
            alreadyPushed: true,
            message: "Submission already synced."
        };
    }

    const extension = getFileExtension(submission.language);

    if (!extension) {
        return {
            success: false,
            error: `Unsupported language: ${submission.language || "unknown"}.`
        };
    }

    if (!/^[a-z0-9-]+$/i.test(submission.problemSlug)) {
        return {
            success: false,
            error: "Invalid problem slug."
        };
    }

    const path =
        `LeetCode/${submission.problemSlug}/Solution.${extension}`;

    const apiUrl =
        `https://api.github.com/repos/${GITHUB_OWNER}/${GITHUB_REPO}/contents/${path}`;

    const headers = {
        Accept: "application/vnd.github+json",
        Authorization: `Bearer ${token}`,
        "X-GitHub-Api-Version": "2022-11-28",
        "Content-Type": "application/json"
    };

    try {
        // Check whether the solution file already exists.
        const existingResponse = await fetch(
            `${apiUrl}?ref=${GITHUB_BRANCH}`,
            { headers }
        );

        let sha;

        if (existingResponse.ok) {
            const existingFile = await existingResponse.json();
            sha = existingFile.sha;
        } else if (existingResponse.status !== 404) {
            return {
                success: false,
                error: `Could not check existing file (HTTP ${existingResponse.status}).`
            };
        }

        const body = {
            message:
                `${sha ? "Update" : "Add"} LeetCode solution: ${submission.problemSlug} (${submission.language})`,
            content: encodeBase64(submission.code),
            branch: GITHUB_BRANCH
        };

        if (sha) {
            body.sha = sha;
        }

        const pushResponse = await fetch(apiUrl, {
            method: "PUT",
            headers,
            body: JSON.stringify(body)
        });

        const result = await pushResponse.json();

        if (!pushResponse.ok) {
            return {
                success: false,
                error: result.message ||
                    `GitHub returned HTTP ${pushResponse.status}.`
            };
        }

        const commitUrl = result.commit?.html_url || "";
        const commitSha = result.commit?.sha || "";

        const historyEntry = {
            submissionId,
            problemSlug: submission.problemSlug,
            language: submission.language,
            status: submission.status,
            path,
            commitUrl,
            commitSha,
            syncedAt: new Date().toISOString()
        };

        // Add the newest successful sync to the front.
        // Re-check the latest stored history before saving.
        const latest = await chrome.storage.local.get([
            "syncedSubmissions"
        ]);

        const latestHistory = latest.syncedSubmissions || [];

        const updatedHistory = [
            historyEntry,
            ...latestHistory.filter(
                item => String(item.submissionId) !== submissionId
            )
        ];

        await chrome.storage.local.set({
            lastPushedSubmissionId: submissionId,
            syncedSubmissions: updatedHistory
        });

        return {
            success: true,
            path,
            commitUrl,
            message: "Solution pushed to GitHub!"
        };
    } catch {
        return {
            success: false,
            error: "Network error while pushing to GitHub."
        };
    }
}