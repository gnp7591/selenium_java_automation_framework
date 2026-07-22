# Pull Request Guidelines

Use this checklist when raising a pull request for this Selenium TestNG automation repository.

## Purpose Of A Good PR

A pull request should make it easy for reviewers to answer three questions:

1. What changed?
2. Why was it changed?
3. How was it verified?

Keep the PR focused, reviewable, and backed by evidence from local or CI verification.

## Before Raising A PR

1. Sync with the target branch:

   ```powershell
   git fetch origin
   git status
   ```

2. Confirm your branch contains only the intended work:

   ```powershell
   git diff origin/main...HEAD
   ```

   If the repository uses a different default branch, replace `main` with that branch name.

3. Check for generated files, local IDE files, and secrets:

   ```powershell
   git status --short
   ```

4. Verify the staged and committed changes are scoped to one logical purpose.

## What A PR Should Include

Every PR should include:

- Clear title
- Short summary of the change
- Reason or problem statement
- Verification steps and results
- Risk or impact notes
- Screenshots, logs, or Allure links when useful
- Any follow-up work that is intentionally left out

For Selenium UI changes, include browser coverage information. For API tests, include the tested endpoint or contract area. For reporting changes, include Allure/report generation verification.

## PR Size And Scope

Prefer small PRs that reviewers can understand in one pass.

Good PR scope examples:

- Add smoke tests for cart checkout
- Fix unstable wait on login page
- Add Allure labels to API tests
- Update TestNG suite grouping
- Refactor one page object for locator stability

Avoid mixing unrelated work, such as:

- Test fixes plus IDE settings
- Documentation rewrite plus framework refactor
- Locator cleanup plus unrelated API test additions
- Generated Allure output plus source changes

If a change is large, split it into smaller PRs by behavior, module, or test area.

## PR Title Standard

Use an action-oriented title:

```text
Add smoke tests for checkout flow
Fix flaky product search wait
Update Allure reporting configuration
Refactor login page object locators
```

Avoid vague titles:

```text
Changes
Fixes
Updated files
Automation work
```

## Recommended PR Description Template

```markdown
## Summary
- 

## Why
- 

## Changes
- 

## Verification
- [ ] `mvn clean test -DsuiteXmlFile=testng-smoke.xml`
- [ ] `mvn clean test -DsuiteXmlFile=testng.xml`
- [ ] `mvn allure:report`
- [ ] Other:

## Evidence
- Allure report:
- Screenshot/logs:
- CI run:

## Risk
- 

## Notes For Reviewers
- 
```

Remove verification lines that do not apply, but always state what was run.

## Verification Expectations

For documentation-only PRs:

```powershell
git diff origin/main...HEAD
```

For Java, Selenium, TestNG, suite, Maven, or config changes:

```powershell
mvn clean test -DsuiteXmlFile=testng-smoke.xml
```

For broader framework changes:

```powershell
mvn clean test
```

For Allure listener, annotations, or report configuration changes:

```powershell
mvn allure:report
```

If verification cannot be run, write the exact reason in the PR description. Do not leave the verification section blank.

## Selenium Automation Review Checklist

Before requesting review, confirm:

- Tests are independent and repeatable.
- Tests do not depend on execution order.
- Test data is controlled, isolated, or clearly documented.
- No credentials, URLs, tokens, or local paths are hardcoded.
- Page Object Model boundaries are respected.
- Locators are stable and readable.
- Explicit waits are used instead of `Thread.sleep()` where possible.
- Assertions validate meaningful user or API behavior.
- Allure annotations and steps are useful, not noisy.
- Screenshots/log capture still works for failures.
- TestNG suite files include only intended tests/groups.

## Review Etiquette

Authors should:

- Keep the PR description current when the scope changes.
- Respond to every review comment or resolve it with a clear reason.
- Push follow-up commits instead of force-pushing during active review unless the team expects rebasing.
- Re-run relevant verification after review fixes.
- Call out risky changes directly.

Reviewers should:

- Focus on correctness, reliability, maintainability, and test value.
- Point to specific files or lines.
- Distinguish blocking issues from suggestions.
- Ask for evidence when behavior is hard to infer from the diff.

## Merge Readiness Checklist

Merge only when:

1. Required reviews are approved.
2. CI checks pass or failures are understood and documented.
3. Relevant local verification has passed or skipped verification is explained.
4. No generated files, IDE files, secrets, or unrelated changes are included.
5. The branch is up to date enough to avoid obvious conflicts.
6. The PR description reflects the final change.

## Common Reasons To Hold A PR

Do not merge until resolved if the PR:

- Adds `target/`, `test-output/`, Allure generated reports, logs, or screenshots.
- Contains credentials, tokens, app passwords, or environment-specific URLs.
- Introduces `Thread.sleep()` without a strong reason.
- Adds brittle XPath or CSS locators when stable identifiers are available.
- Changes shared framework behavior without targeted verification.
- Hides failures by weakening assertions or disabling tests without explanation.
- Mixes unrelated changes that should be reviewed separately.

## After Merge

After a PR is merged:

```powershell
git checkout main
git pull origin main
```

Then delete the local branch if it is no longer needed:

```powershell
git branch -d your-branch-name
```

If the default branch is not `main`, use the correct default branch name.

## Codex Reference Notes

When Codex helps prepare a PR in this repo:

- Inspect `git status --short` before making recommendations.
- Do not include unrelated local modifications in the PR summary.
- State exactly which files changed for the PR.
- Mention verification commands and whether they passed, failed, or were not run.
- Highlight Selenium/TestNG reliability risks before style suggestions.
- Keep generated artifacts and secrets out of the PR.
