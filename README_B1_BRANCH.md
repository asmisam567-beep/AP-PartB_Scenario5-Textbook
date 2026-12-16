# B1 feature branch – Scenario 5 (Group 45)

This is a focused feature-branch overlay based directly on the supplied clean `main` archive.
It adds the Scenario 5 textbook rule/service layer, custom checked exceptions, the five user-facing
tool controllers/services, the Scenario 5 module integration and B1 unit tests.

B4-specific guardrail implementations and tests are intentionally excluded. The generic
`ScopeInputGuardrail` remains as the framework's worked example; B4 is delivered separately.

## B1 brief coverage
- Rules 1–4 are enforced in Java services, with checked rule-specific exceptions.
- Tools cover searching books, suggesting prices, finding listings, creating listings and expressing interest.
- Unit tests cover the textbook rules and tool/service behavior.

Before opening the PR, run `mvn clean verify` and confirm the fixed-clock cases match the
Group 45 seeded values. Keep your own real commits and do not claim another member's work.
