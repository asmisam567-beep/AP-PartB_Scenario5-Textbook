# ITS66704 – Scenario 5: clean integration base (Group 45)

This archive is intended to become the initial `main` branch of the existing group repository.
It contains the application framework, JavaFX UI, configuration, shared infrastructure,
Scenario 5 seed data, memory/RAG/trace components and the generic worked-example guardrail.

**Scenario 5 B1 business-rule implementation/tools and B4 scenario-specific guardrails are intentionally absent.**
They are supplied as separate feature-branch archives. The generic `ScopeInputGuardrail` and
`MyOutputGuardrail` placeholders are framework examples, not the Scenario 5 B4 implementation.

## Build
Requires Java 21 and Maven 3.9+:
```bash
mvn clean verify
```

## Integration plan
- Set this project as the repository's `main` branch.
- Create `feature/B1-house-rules-tools` from `main`; add the B1 branch implementation and open a PR to `main`.
- Create `feature/B4-guardrails` from `main`; add the B4 guardrails and tests and open a PR to `main`.
- Resolve shared registration changes in `MyScenarioModule` together. Do not replace the whole file blindly.
- Keep the provided trace package and watermark intact. Never edit or fabricate trace evidence.

The brief requires B1 rules 1–4 to be enforced deterministically in Java with custom checked
exceptions, tools for user actions, boundary tests and a green `mvn verify`. B4 requires an
output guardrail for rule 5, at least two further guardrails from the A5 threat model, unit tests
for each guardrail and red-team outcomes.
