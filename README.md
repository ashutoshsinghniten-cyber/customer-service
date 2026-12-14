# customer-service

Customer master-data service for the ACME Order Platform. Source of truth for customer records.

- **Port:** 8081  **Schema:** `customer_db`  **Stack:** Spring Boot 3.2.5 / Java 17 / MySQL 8
- **Public API (v1):** `/api/v1/customers` — CRUD, `GET /{id}`, `GET /{id}/contact`, `GET /status/{status}`

## Run
```bash
mvn spring-boot:run        # needs MySQL 8 on localhost:3306 (root/root)
```
