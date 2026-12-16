# ITS66704 – Scenario 5: Textbook Exchange Agent (Group 45)

This repository is the **OG shared Part B starter** for Group 45. It preserves the original Scenario 5 skeleton and its existing baseline code. It is prepared with one integration branch (`main`) and three workstream branches for B1, B4 and B5.

## Requirements

- Java 21
- Maven 3.9+
- Ollama or another supported model provider configured in `config.properties`

## Build and test

From the project root:

```bash
mvn clean verify
```

## Run the application

```bash
mvn -q exec:java -Dexec.mainClass=my.edu.taylors.ap.App
```

## Prepared branches

| Branch | Assignment | Scope |
|---|---|---|
| `main` | Shared base | OG skeleton and final integration |
| `b1-house-rules-tools` | B1 | T1–T4 house-rule enforcement, checked exceptions, textbook tools and tests |
| `b4-guardrails` | B4 | T5 output privacy, at least two additional guardrails, tests and red-team results |
| `b5-chat-memory` | B5 | Per-user persistence, restart/isolation/corruption tests and memory-window justification |

All branches initially point to the same OG base commit. This is intentional: each member starts from the same stable skeleton and adds only their assigned work. See [`docs/PART_B_BRANCH_ASSIGNMENTS.md`](docs/PART_B_BRANCH_ASSIGNMENTS.md) for ownership and [`docs/GITHUB_WORKFLOW.md`](docs/GITHUB_WORKFLOW.md) for push/PR commands.

## Important existing code

The OG base already includes the textbook domain service and seeded rules, the T5 contact-privacy guardrail, the generic input guardrail, and a file-backed per-user chat memory store. These are baseline implementations to review and extend. The assignment requirements are not considered complete merely because these starter classes exist.

`TextbooksModule.java` is a shared integration point: B1 adds tools, while B4 registers guardrails. Coordinate those edits and preserve both sets of registrations. B5 primarily owns the memory package and its tests.

## Project constraints

- Keep `group.number=45` and the seeded scenario values unchanged.
- Preserve the watermark, trace package and genuine JSONL traces.
- Keep money in sen; do not use `double` for money.
- Do not add Spring Boot or SQL.
- Do not edit seed records or fabricate trace/test evidence.
