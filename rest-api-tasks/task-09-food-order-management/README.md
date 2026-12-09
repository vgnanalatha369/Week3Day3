# Food Order Management System

Spring Boot 3 / Java 17 / Spring Data JPA / MySQL

- Database: `food_order_management` (auto-created)
- Table: `food_orders`
- Entity: `FoodOrder`, fields: orderId (auto), customerName, phoneNumber, foodItem, quantity, totalAmount, orderStatus, orderDate
- Port: 8089

## Run

1. Install Java 17+, Maven and MySQL.
2. Edit `src/main/resources/application.properties` (MySQL username/password).
3. `mvn spring-boot:run`, or import the folder as a Maven project in IntelliJ / Eclipse / STS and run `FoodordermanagementApplication`.

## CRUD endpoints

| Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/orders` | Create (returns 201) |
| GET | `/api/orders` | Get all |
| GET | `/api/orders/{id}` | Get by ID |
| PUT | `/api/orders/{id}` | Update (full) |
| DELETE | `/api/orders/{id}` | Delete |

## Additional endpoints

| Method | Endpoint | Operation |
|---|---|---|
| GET | `/api/orders/phone/{phoneNumber}` | Orders by customer phone number |
| GET | `/api/orders/status/{orderStatus}` | Orders by status |
| GET | `/api/orders/high-value?above=500` | Orders with total amount greater than 500 (default 500) |
| PUT | `/api/orders/{id}/status` | Update status. Body: {"orderStatus":"PREPARING"} (PREPARING, READY or DELIVERED) |

## Notes

- Validation errors return 400 with a field-wise message map; unknown IDs return 404 with a clear message.
- orderStatus defaults to PLACED and orderDate defaults to today when not provided.

## Sample request

```
POST http://localhost:8089/api/orders
Content-Type: application/json

{"customerName":"Priya","phoneNumber":"9988776655","foodItem":"Chicken Biryani","quantity":2,"totalAmount":640.0}
```
