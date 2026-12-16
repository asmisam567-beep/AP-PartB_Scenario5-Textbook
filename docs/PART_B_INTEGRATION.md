# Part B integration notes

The OG base is intentionally the common starting point for B1, B4 and B5. It already includes working framework code and baseline implementations; branch owners should inspect and extend these rather than replace the skeleton wholesale.

## Existing baseline to preserve

- Scenario selection and Group 45 seeding are configured in `config.properties` and `config/`.
- The textbook domain is in `scenario/textbooks/`. `TextbookService` already contains the core T1–T4 calculations/validation, and `TextbooksModule` currently exposes structured listing validation but returns an empty conversational tool list.
- T5 contact privacy is represented by `ContactPrivacyGuardrail`; the generic `ScopeInputGuardrail` is already available.
- `FileChatMemoryStore` already persists per-user messages under `runtime/memory/`; `AgentRuntime` wires it into `AssistantFactory`, which uses `MEMORY_WINDOW = 20`.
- Existing tests cover some textbook rules, guardrails and memory behavior. Extend the tests to cover the full Part B requirements and boundary cases.

## Known shared-file integration point

`src/main/java/my/edu/taylors/ap/scenario/textbooks/TextbooksModule.java` is used by both B1 and B4:
- B1 contributes the Scenario 5 conversational tools and their registration in `tools()`.
- B4 contributes the Scenario 5 guardrail registrations in `inputGuardrails()` / `outputGuardrails()`.

These changes can coexist. During review, check that neither branch accidentally removes the other's registrations. If both branches modify this file, merge sequentially and resolve the combined result on `main`.

## Final integration checklist

- [ ] B1 T1–T4 enforcement uses Java services and checked rule exceptions.
- [ ] B1 tools cover the necessary textbook exchange actions and validate user identity/arguments.
- [ ] B1 tests cover each rule and boundary cases with the injected clock.
- [ ] B4 T5 privacy output guardrail remains active and does not misclassify valid ISBN-13 values.
- [ ] B4 has at least two additional distinct guardrails, model-free tests for every guardrail, and a red-team results table.
- [ ] B5 demonstrates two-user isolation, persistence across restart, a justified memory window, and corrupted-file handling.
- [ ] `mvn clean verify` passes after all merges.
- [ ] Real trace evidence is preserved unchanged; no fabricated traces or test results.
