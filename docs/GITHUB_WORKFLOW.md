# GitHub workflow – Group 45

## One-time repository setup
1. Create/open the existing private group repository.
2. Upload the contents of `main-clean.zip` to the repository's `main` branch.
3. In GitHub, open Settings → Branches and set `main` as the default branch.
4. Invite all group members as collaborators.

## B1 branch
```bash
git clone <YOUR-EXISTING-REPOSITORY-URL>
cd <YOUR-REPOSITORY-FOLDER>
git switch main
git pull origin main
git switch -c feature/B1-house-rules-tools
```
Copy the B1 archive contents over the repository root, review `git status`, then:
```bash
mvn clean verify
git add <the-B1-files>
git commit -m "Implement B1 textbook house rules and tools"
git push -u origin feature/B1-house-rules-tools
```
Open a pull request with base `main` and compare `feature/B1-house-rules-tools`.

## B4 branch
Start from an updated `main`:
```bash
git switch main
git pull origin main
git switch -c feature/B4-guardrails
```
Copy the files from the B4 archive into their matching `src/main/java` and `src/test/java`
paths. Register them in the Scenario 5 module (after B1 is merged, this is `TextbooksModule`):
- input: `ProhibitedItemInputGuardrail` and `FakeInstructionInputGuardrail`
- output: `ContactPrivacyGuardrail`
Keep the generic `ScopeInputGuardrail` as well.
Run `mvn clean verify`, commit, push, and open a PR targeting `main`.

## Merge order
Merge B1 first, then rebase/update B4 against `main` and resolve the single module-registration
change with the integrator. Never force-push to `main`; never edit trace evidence.
