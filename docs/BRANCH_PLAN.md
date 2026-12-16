# Group 45 branch plan

`main` is the clean shared integration base. Scenario 5 B1 business-rule implementation/tools
and B4 scenario-specific guardrails are kept out of this base.

## Branches
- `feature/B1-house-rules-tools`: B1 rule services, checked exceptions, user tools and tests.
- `feature/B4-guardrails`: B4 rule-5 output guardrail, two additional threat-model guardrails and tests.

Create each feature branch from `main`, copy only its relevant files, commit, push and open a pull
request targeting `main`. Review shared registration edits before merging.
