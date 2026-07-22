# Git Guidelines

Use this file as the working checklist before committing changes in this Selenium TestNG automation repo.

## Commit Only Source And Project Files

Commit files that define the automation framework, tests, configuration, and documentation:

- `src/main/**`
- `src/test/**`
- `pom.xml`
- `testng*.xml`
- `api-suite.xml`
- Project documentation such as `README.md`, `AGENTS.md`, setup guides, and workflow docs
- Reusable scripts such as `run-tests.ps1` and `run-tests.bat`
- CI workflow files under `.github/**`

Do not commit generated output, local IDE state, secrets, or machine-specific files:

- `target/`
- `test-output/`
- Allure generated reports and result output
- `.idea/`, `.settings/`, `.vscode/`, `*.iml`
- Browser driver binaries, downloaded tools, screenshots, logs, and temporary files
- Credentials, tokens, Gmail app passwords, API keys, database URLs, or `.env` files

## Before Staging

1. Review the working tree:

   ```powershell
   git status --short
   ```

2. Inspect the actual changes:

   ```powershell
   git diff
   ```

3. Make sure no generated files, local IDE files, or secrets are present.

4. For test code changes, confirm the change follows the existing Page Object Model, base test, driver factory, listener, utility, and config patterns.

## Verification Before Commit

For documentation-only changes, at minimum check `git diff` and confirm no unwanted files are staged.

For Java, Selenium, TestNG, Maven, Allure, config, or suite changes, run the smallest relevant verification first:

```powershell
mvn clean test -DsuiteXmlFile=testng-smoke.xml
```

If the smoke suite is not relevant or is too broad, run the targeted TestNG suite:

```powershell
mvn clean test -DsuiteXmlFile=testng.xml
```

When reporting or Allure behavior changes, also generate the report:

```powershell
mvn allure:report
```

If a required verification cannot be run, mention the reason in the commit notes or pull request description.

## Staging Rules

Stage intentionally. Prefer explicit file paths instead of `git add .` when unrelated local changes exist:

```powershell
git add src/test/java/path/to/File.java testng-smoke.xml
```

Check staged content before committing:

```powershell
git diff --cached
```

If you accidentally stage the wrong file, unstage it without changing the file:

```powershell
git restore --staged path/to/file
```

## Commit Message Style

Use short, action-focused commit messages. Good examples:

```text
Add smoke coverage for cart checkout
Fix wait condition on login page
Update Allure setup documentation
Refactor API payload loading utility
```

Keep one logical change per commit. Avoid mixing unrelated documentation, IDE settings, test fixes, and framework refactors in the same commit.

## Branching Guidance

Use a branch name that describes the work:

```powershell
git checkout -b feature/cart-smoke-tests
git checkout -b fix/login-wait-timeout
git checkout -b docs/git-guidelines
```

Before pushing, check current branch and upstream status:

```powershell
git branch --show-current
git status
```

## Push Checklist

Before pushing:

1. `git status --short` shows only intended committed or untracked files.
2. `git log --oneline -5` shows the expected commit message.
3. Verification command results are known.
4. No local-only files or secrets are included.

Push the branch:

```powershell
git push -u origin your-branch-name
```

## Codex Reference Notes

When Codex prepares or reviews commits in this repo:

- Do not revert user changes unless explicitly asked.
- Do not stage unrelated modified files.
- Always inspect `git status --short` and staged diff before suggesting a commit.
- Prefer narrow, testable commits aligned to Selenium/TestNG framework boundaries.
- Run or recommend the smallest relevant Maven/TestNG verification.
- Clearly state any verification that was skipped or failed.
