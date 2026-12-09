# Product Inventory Management

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `inventory_management` (auto-created)
- Table: `products`
- Entity: `Product`, fields: productId (auto), productName, category, price, quantity, brand, description
- Port: 8083

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `InventorymanagementApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/products` | Create (returns 201) |
| GET | `/api/products` | Get all |
| GET | `/api/products/{id}` | Get by ID |
| PUT | `/api/products/{id}` | Update (full) |
| DELETE | `/api/products/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/products/category/{category}` | Products by category |
| GET | `/api/products/low-stock?below=10` | Products with quantity below 10 (default 10) |
| PUT | `/api/products/{id}/price-quantity` | Update price and quantity. Body: {"price": 899, "quantity": 40} |
| GET | `/api/products/inventory-value` | Total inventory value = sum(price x quantity) |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.


## Sample request

```
POST http://localhost:8083/api/products
Content-Type: application/json

{"productName":"Wireless Mouse","category":"Electronics","price":799.0,"quantity":25,"brand":"Logitech","description":"2.4GHz wireless mouse"}
```
