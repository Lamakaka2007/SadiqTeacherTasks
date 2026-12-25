# Library Manager

Spring Boot lab: validation, exception handling, Spring Security (observation only) and Thymeleaf.

## Run in IntelliJ IDEA

1. **File → Open** and choose this folder (`Task 8`).
2. Wait until Maven loads the dependencies. The project SDK must be 17 or newer.
3. Open `LibraryApplication` and press the green Run button.

Port 8080 must be free, so stop other running copies first.

| Address | What it is |
|---|---|
| http://localhost:8080/books | list of books |
| http://localhost:8080/books/new | form |
| http://localhost:8080/api/books | REST API |
| http://localhost:8080/h2-console | database (JDBC URL `jdbc:h2:mem:library`, user `sa`, empty password) |

The database is in memory, so it is empty after every restart.

## Tests

Right-click `src/test/java` → **Run 'All Tests'**.

## Files

- [ANSWERS.md](ANSWERS.md) — answers for subtasks 2.3, 4.2 and 4.3
- `screenshots/` — results of the checks

| Screenshot | Subtask |
|---|---|
| 01-startup | 0.1 |
| 02-h2-console-book-table | 0.2, 1.1 |
| 03-api-create-and-list | 1.5 |
| 04-api-validation-400 | 2.2, 3.3 |
| 05-without-valid-experiment | 2.3 |
| 06-api-not-found-404 | 3.3 |
| 07-api-duplicate-isbn-409 | 3.4 |
| 08-security-generated-password | 4.1 |
| 09-security-401 | 4.1 |
| 10-security-login-page, 11-security-after-login | 4.1 |
| 12-security-removed | 4.4 |
| 13-list-empty | 5.3 |
| 14-list-zebra-badge-status | 5.2, 5.3, 5.5, 6.2, 6.3 |
| 15-details-page | 5.4, 5.5, 8.2 |
| 16-css-file | 6.2 |
| 17-form-empty | 7.1, 7.2, 8.2 |
| 18-form-errors | 7.3 |
| 19-form-saved-message | 7.3, 7.4 |
| 20-message-gone-after-refresh | 7.4 |
