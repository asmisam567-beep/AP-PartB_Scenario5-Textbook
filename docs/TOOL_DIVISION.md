# Scenario 5 – tool ownership

The clean `main` branch intentionally does not contain the B1 Scenario 5 business-rule/tool
implementation. The B1 feature branch provides the shared textbook rule/service layer and the
user-facing tool controllers/services. Divide the tools among group members and preserve each
member's own commits.

Suggested responsibilities:
- Search books
- Suggest resale price
- Find listings and calculate buyer total
- Create and validate listings
- Express interest in a listing

The integrator should coordinate changes to `TextbooksModule.tools()` and avoid parallel,
conflicting edits to the same registration method.
