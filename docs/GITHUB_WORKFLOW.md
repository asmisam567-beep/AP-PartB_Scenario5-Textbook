# Group 45 – GitHub workflow for Part B

## 1. Repository owner: create the shared repository

1. Create a **new private GitHub repository** for Part B. Do not reuse an old submitted Part A repository.
2. Extract `Scenario5_Group45_PartB_GitHub_Starter.zip` and open the project folder containing `.git`.
3. Add the new GitHub URL and push the four prepared branches:

```bash
git remote add origin <NEW_PRIVATE_GITHUB_REPOSITORY_URL>
git push -u origin main
git push -u origin b1-house-rules-tools
git push -u origin b4-guardrails
git push -u origin b5-chat-memory
```

4. Invite the group members under **Settings → Collaborators** and have them accept.
5. Protect `main` if desired; members should use pull requests rather than pushing implementation work directly to `main`.

## 2. Each member: clone and switch to the assigned branch

Clone the same repository. Do not create a separate repository for your work.

```bash
git clone <NEW_PRIVATE_GITHUB_REPOSITORY_URL>
cd <REPOSITORY_FOLDER>
git fetch origin
```

Choose only the branch assigned to you:

```bash
git switch --track origin/b1-house-rules-tools
# OR
git switch --track origin/b4-guardrails
# OR
git switch --track origin/b5-chat-memory
```

If you are using the starter ZIP directly, the branches already exist locally; use `git switch <branch-name>` instead.

## 3. Work, test and push

Before editing, confirm your branch and working tree:

```bash
git branch --show-current
git status
```

Make changes only within your assigned workstream. Then run:

```bash
mvn clean verify
git status
git add <your-changed-files>
git commit -m "Complete Part B <B1/B4/B5> work"
git push -u origin <your-branch-name>
```

Use a commit message that accurately describes the work. Review `git status` before staging; do not blindly stage unrelated files.

## 4. Open a pull request

On GitHub, open **Pull requests → New pull request**. Set:
- **base:** `main`
- **compare:** your assigned branch

Describe the implementation, files changed, tests run and any known limitations. Do not merge your own branch without the group's agreed review.

## 5. Integrator: merge and verify

Merge one pull request at a time. B1 and B4 both may change `TextbooksModule.java`; resolve that shared-file overlap by preserving both the tools and guardrail registrations. B5 is mainly isolated to the memory package and its tests.

After each merge:

```bash
git switch main
git pull origin main
mvn clean verify
```

If the build fails, fix it on an integration/fix branch and merge the fix through a pull request. Never force-push to `main` or overwrite another member's branch.
