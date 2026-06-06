# Inventory Search API

A Spring Boot REST API to search inventories based on optional filter criteria.

## Tech Stack
- Java 21
- Spring Boot 3.2.5
- Spring Data JPA + MySQL
- SpringDoc OpenAPI (Swagger UI)
- Lombok

## How to Run

**Prerequisites:** Java 21, Maven, MySQL running on localhost:3306

1. Create the database (if not already created):
```sql
CREATE DATABASE inventory_db;
```

2. Run the app:
```bash
mvn spring-boot:run
```

The app auto-creates the `inventory` table and loads seed data on first run.

## Search API

```
GET /api/inventories/search
```

All query parameters are optional. When multiple filters are provided, they are combined as AND conditions.

| Parameter   | Type       | Description                        |
|-------------|------------|------------------------------------|
| name        | String     | Partial match on name              |
| category    | String     | Exact match (case-insensitive)     |
| subcategory | String     | Exact match (case-insensitive)     |
| model       | String     | Exact match (case-insensitive)     |
| seller      | String     | Exact match (case-insensitive)     |
| location    | String     | Exact match (case-insensitive)     |
| minPrice    | BigDecimal | Minimum price (inclusive)          |
| maxPrice    | BigDecimal | Maximum price (inclusive)          |
| minStock    | Integer    | Minimum stock quantity (inclusive) |
| page        | int        | Page number, default 0             |
| size        | int        | Page size, default 10              |

### Example Requests

Get all inventories:
```
GET http://localhost:8080/api/inventories/search
```

Search by category:
```
GET http://localhost:8080/api/inventories/search?category=Electronics
```

Search by category and price range:
```
GET http://localhost:8080/api/inventories/search?category=Electronics&minPrice=10000&maxPrice=50000
```

Search by name (partial) and location:
```
GET http://localhost:8080/api/inventories/search?name=samsung&location=Mumbai
```

With pagination:
```
GET http://localhost:8080/api/inventories/search?category=Electronics&page=0&size=5
```

## Swagger UI

Once the app is running, visit:
```
http://localhost:8080/swagger-ui.html
```

## Design Approach

The search uses **JPA Specifications** to build dynamic queries. Each filter parameter is added as a predicate only if it's provided — if nothing is passed, all records are returned. This avoids writing separate query methods for every filter combination.

String filters (name) use `LIKE` for partial matching. Category, subcategory, model, seller, and location use exact match but are case-insensitive. Price and stock filters use `>=` / `<=` range checks.

## Assumptions

- All filter parameters are optional; passing none returns all inventories
- Multiple filters are treated as AND conditions
- Name search is a partial (contains) match; other string fields are exact match
- Pagination defaults to page 0, size 10, sorted by name ascending
- `data.sql` seeds 10 sample records for testing; `INSERT IGNORE` prevents duplicate inserts on restart
