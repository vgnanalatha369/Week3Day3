# Banking Account Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `banking_management` (auto-created)
- Table: `accounts`
- Entity: `Account`, fields: accountId (auto), accountHolderName, accountNumber, accountType, branch, balance, email
- Port: 8087

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `BankingmanagementApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/accounts` | Create (returns 201) |
| GET | `/api/accounts` | Get all |
| GET | `/api/accounts/{id}` | Get by ID |
| PUT | `/api/accounts/{id}` | Update (full) |
| DELETE | `/api/accounts/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/accounts/type/{accountType}` | Accounts by account type |
| GET | `/api/accounts/high-balance?above=100000` | Accounts with balance greater than 1,00,000 (default 100000) |
| PUT | `/api/accounts/{id}/holder` | Update holder details. Body (any of): {"accountHolderName":"..","email":"..","branch":".."} |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.
- Duplicate account number returns 409 Conflict.
- CRUD only: no deposits, withdrawals, transfers or payments are implemented.

## Sample request

```
POST http://localhost:8087/api/accounts
Content-Type: application/json

{"accountHolderName":"Lakshmi Devi","accountNumber":"SB1000123456","accountType":"SAVINGS","branch":"Hyderabad Main","balance":150000.0,"email":"lakshmi@mail.com"}
```
