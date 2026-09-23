
# CommitGremlin 👾
### Automate the sync. Keep the streak.

CommitGremlin is a Chrome extension that bridges LeetCode and GitHub by automating the process of saving accepted coding solutions. It detects successful submissions, extracts the solution code, and syncs it to a configured GitHub repository.

Built for developers who want to spend less time managing files and more time solving problems.

## The Problem

Maintaining a GitHub archive of coding practice often involves repetitive steps—copying solutions, creating files, organizing folders, and pushing updates.

CommitGremlin streamlines this workflow by bringing submission detection, code extraction, and GitHub syncing into one browser extension.

## Key Features

- **Automatic Detection** — Identifies accepted LeetCode submissions.
- **Code Extraction** — Retrieves submitted code and relevant problem details.
- **GitHub Integration** — Uploads solutions to a user-configured repository.
- **Duplicate Protection** — Helps avoid syncing the same submission repeatedly.
- **Local Persistence** — Stores submission data using Chrome Storage.
- **Quick Controls** — Manage GitHub settings, test connections, trigger manual pushes, and view sync status through the extension popup.

## Workflow

```text
LeetCode
   ↓
Accepted Submission
   ↓
Code & Metadata Extraction
   ↓
Local Submission Storage
   ↓
GitHub Sync
   ↓
Organized Solution Archive
```

## Built With

| Technology | Role |
|---|---|
| JavaScript | Core extension functionality |
| Chrome Extension Manifest V3 | Extension architecture |
| Chrome Storage API | Local data persistence |
| GitHub Contents API | Solution file uploads |

## Getting Started

### Prerequisites

- Google Chrome
- A GitHub account
- A GitHub repository for storing solutions
- A GitHub Personal Access Token with the required repository permissions

### Installation

**1. Get the source code**

Clone the repository or download it as a ZIP and extract the files.

```bash
git clone <YOUR-REPOSITORY-URL>
```

**2. Load CommitGremlin into Chrome**

1. Navigate to `chrome://extensions/`.
2. Enable **Developer mode**.
3. Select **Load unpacked**.
4. Choose the project directory containing `manifest.json`.

**3. Configure GitHub**

1. Open the CommitGremlin extension popup.
2. Enter your GitHub username and target repository.
3. Add your Personal Access Token.
4. Select **Test Connection** to verify access.

**4. Start syncing**

Open LeetCode, submit a solution, and wait for an Accepted result. CommitGremlin will detect the submission and initiate the configured sync workflow.

Check your GitHub repository to confirm that the solution has been uploaded.

## Project Structure

```text
CommitGremlin/
├── manifest.json
├── content.js
├── background.js
├── popup.html
├── popup.js
├── popup.css
└── README.md
```

## Security

CommitGremlin uses a GitHub Personal Access Token to authenticate repository operations.

- Never commit API tokens or credentials.
- Restrict token access to the intended repository.
- Grant only the permissions required for syncing.
- Review extension permissions before installation.

## Development Status

CommitGremlin is a personal project under active development. Ongoing improvements focus on sync reliability, submission handling, and history tracking.

## Roadmap

- Improve sync-history reliability
- Strengthen error handling and status feedback
- Expand language and submission handling
- Refine the extension popup experience
- Explore Chrome Web Store distribution

## Author

**Pranitha P**  
[GitHub](https://github.com/pranithaa-p)

---

*Less copy-paste. More problem-solving. Happy syncing!*