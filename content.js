
console.log("👹 CommitGremlin: Extractor loaded");

let lastProcessedId = null;
let debounceTimer = null;

const processingIds = new Set();
const lastAttemptAt = new Map();

const RETRY_DELAY = 5000;

function getSubmissionDetails() {
    const url = window.location.href;

    // Standard problem submission URL.
    const problemMatch = url.match(
        /\/problems\/([^/]+)\/submissions\/(\d+)/
    );

    if (problemMatch) {
        return {
            problemSlug: problemMatch[1],
            submissionId: problemMatch[2],
            url
        };
    }

    // Alternative LeetCode submission detail URL.
    const detailMatch = url.match(
        /\/submissions\/detail\/(\d+)/
    );

    if (detailMatch) {
        const slugMatch = url.match(/\/problems\/([^/]+)/);

        if (!slugMatch) return null;

        return {
            problemSlug: slugMatch[1],
            submissionId: detailMatch[1],
            url
        };
    }

    return null;
}

function normalizeLanguage(value) {
    if (!value) return null;

    const language = value
        .toLowerCase()
        .replace(/[\s._-]/g, "");

    const languages = {
        java: "java",
        python: "python3",
        python3: "python3",
        cpp: "cpp",
        "c++": "cpp",
        c: "c",
        csharp: "csharp",
        "c#": "csharp",
        javascript: "javascript",
        typescript: "typescript",
        go: "go",
        golang: "go",
        rust: "rust",
        kotlin: "kotlin",
        swift: "swift",
        ruby: "ruby",
        php: "php",
        scala: "scala",
        mysql: "mysql",
        mssql: "mssql",
        postgresql: "postgresql"
    };

    return languages[language] || null;
}

function detectLanguage(codeElement) {
    // First, inspect syntax-highlighting classes.
    const classNames = [
        codeElement?.className,
        codeElement?.parentElement?.className
    ].filter(Boolean).join(" ");

    const classMatch = classNames.match(
        /(?:language|lang)-([\w+#.-]+)/i
    );

    if (classMatch) {
        const language = normalizeLanguage(classMatch[1]);

        if (language) return language;
    }

    // Next, inspect likely language selectors in the UI.
    const selectors = [
        '[role="combobox"]',
        '.ant-select-selection-item',
        'button',
        '[data-cy*="lang"]'
    ];

    for (const selector of selectors) {
        const elements = document.querySelectorAll(selector);

        for (const element of elements) {
            const text = element.innerText?.trim();

            if (!text || text.length > 30) continue;

            const language = normalizeLanguage(text);

            if (language) return language;
        }
    }

    return null;
}

function extractCode() {
    // Prefer the actual code block over arbitrary page <pre> elements.
    const codeElement = document.querySelector("pre code");

    const preElement = codeElement
        ? codeElement.closest("pre")
        : document.querySelector("pre");

    if (!preElement) {
        console.warn("⚠️ Code element not found");
        return null;
    }

    const rawCode = preElement.innerText || "";

    if (!rawCode.trim()) {
        console.warn("⚠️ Extracted code is empty");
        return null;
    }

    let lines = rawCode.split("\n");

    // Remove line numbers only if the block appears to be numbered.
    const numberedLines = lines.filter(
        line => /^\s*\d+\s+/.test(line)
    ).length;

    if (
        numberedLines > 0 &&
        numberedLines >= Math.ceil(lines.length * 0.7) &&
        /^\s*1\s+/.test(lines[0])
    ) {
        lines = lines.map(
            line => line.replace(/^\s*\d+\s+/, "")
        );
    }

    const cleanCode = lines.join("\n").trim();

    if (!cleanCode) return null;

    const language = detectLanguage(codeElement || preElement);

    return {
        code: cleanCode,
        language: language || "unknown"
    };
}

async function extractSubmission() {
    const details = getSubmissionDetails();

    if (!details) return;

    const { problemSlug, submissionId, url } = details;

    if (
        submissionId === lastProcessedId ||
        processingIds.has(submissionId)
    ) {
        return;
    }

    const now = Date.now();
    const lastAttempt = lastAttemptAt.get(submissionId) || 0;

    if (now - lastAttempt < RETRY_DELAY) return;

    const pageText = document.body.innerText || "";

    if (!/\bAccepted\b/.test(pageText)) return;

    const extracted = extractCode();

    if (!extracted) return;

    const submission = {
        problemSlug,
        submissionId,
        language: extracted.language,
        status: "Accepted",
        code: extracted.code,
        url
    };

    processingIds.add(submissionId);
    lastAttemptAt.set(submissionId, now);

    try {
        await chrome.storage.local.set({
            pendingSubmission: submission
        });

        console.log("📦 Submission saved locally", {
            problemSlug,
            submissionId,
            language: submission.language
        });

        const response = await chrome.runtime.sendMessage({
            type: "AUTO_PUSH_SUBMISSION",
            submission
        });

        if (response?.success) {
            lastProcessedId = submissionId;

            console.log(
                response.alreadyPushed
                    ? "ℹ️ Submission already synced."
                    : "🚀 Automatically synced to GitHub!",
                response
            );
        } else {
            console.error(
                "❌ Auto-sync failed:",
                response?.error || "Unknown error."
            );
        }
    } catch (error) {
        console.error(
            "👹 CommitGremlin error:",
            error.message
        );
    } finally {
        processingIds.delete(submissionId);
    }
}

function scheduleExtraction() {
    clearTimeout(debounceTimer);

    debounceTimer = setTimeout(
        extractSubmission,
        1000
    );
}

// Watch for LeetCode's dynamically rendered content.
const observer = new MutationObserver(scheduleExtraction);

if (document.body) {
    observer.observe(document.body, {
        childList: true,
        subtree: true,
        characterData: true
    });
}

// Handle browser back/forward navigation.
window.addEventListener("popstate", scheduleExtraction);

// Handle SPA navigation via history API.
const originalPushState = history.pushState;

history.pushState = function (...args) {
    originalPushState.apply(this, args);
    scheduleExtraction();
};

window.addEventListener("load", scheduleExtraction);

scheduleExtraction();