# Library Book Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `library_management` (auto-created)
- Table: `books`
- Entity: `Book`, fields: bookId (auto), bookName, author, publisher, category, price, availableCopies
- Port: 8084

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `LibrarymanagementApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/books` | Create (returns 201) |
| GET | `/api/books` | Get all |
| GET | `/api/books/{id}` | Get by ID |
| PUT | `/api/books/{id}` | Update (full) |
| DELETE | `/api/books/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/books/author/{author}` | Search books by author |
| GET | `/api/books/category/{category}` | Books by category |
| GET | `/api/books/available?above=0` | Books with available copies greater than zero |
| PUT | `/api/books/{id}/issue` | Issue a book (availableCopies - 1); 400 if none available |
| PUT | `/api/books/{id}/return` | Return a book (availableCopies + 1) |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.


## Sample request

```
POST http://localhost:8084/api/books
Content-Type: application/json

{"bookName":"Clean Code","author":"Robert C. Martin","publisher":"Prentice Hall","category":"Programming","price":550.0,"availableCopies":5}
```
