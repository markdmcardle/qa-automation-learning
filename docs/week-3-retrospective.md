## Week 3 Retrospective

### What went well?
- I built a full validation test suite covering positive, negative, boundary, and edge case scenarios.
- I created a production-style split between application code in `src/main/java` and test code in `src/test/java`.
- I used `@BeforeEach` consistently to keep tests independent from each other.
- I wrote clear, behaviour-focused test names throughout.
- I learned and applied parameterized tests using `@ValueSource`, `@NullAndEmptySource`, and `@CsvSource`.
- I ran all tests successfully in both IntelliJ and Maven.

### What was difficult?
- Understanding why parameterized test methods need a parameter in the signature when regular tests do not.
- Knowing when `@NullAndEmptySource` is enough versus when to combine it with `@ValueSource`.
- Avoiding duplicate test coverage once parameterized tests were added.
- Deciding whether to keep or remove individual tests that were already covered by parameterized versions.

### What did I learn?
- Parameterized tests remove duplication by running the same logic with different data — one method replaces many.
- `@ValueSource` provides a simple list of values, `@CsvSource` allows multiple parameters per row, and `@NullAndEmptySource` covers null and empty
  automatically.
- Boundary testing is one of the most important test types — most bugs happen at the edges of rules.
- Null, empty, and blank are three distinct failure modes that need to be tested separately.
- Commented-out code is acceptable in a learning repo to show progression, but in production code it would be removed and the git history used instead.
- Good test design matters before you ever touch Selenium or a browser.

### What would I improve next time?
- Move the method signature onto the same line as the method name consistently.
- Add AAA comments to a few tests early on as practice, then drop them once the pattern is natural.
- Commit at smaller intervals — one commit per test group rather than one large commit at the end.