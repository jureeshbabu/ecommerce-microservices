# E-Commerce Microservices

Two Spring Boot 2.7 (Java 8) microservices demonstrating synchronous **OpenFeign** communication and asynchronous **Kafka** events, each with its own MySQL database (database-per-service).

## Architecture
```mermaid
flowchart LR
  Client -->|POST /api/customers| CS[customer-service :8081] --> CDB[(customer_db)]
  Client -->|POST /api/orders| OS[order-service :8082] --> ODB[(order_db)]
  OS -->|OpenFeign GET customer| CS
  OS -->|order-created event| Kafka[(Kafka)] --> Consumer[Notification consumer]
```

**Flow:** placing an order first validates the customer synchronously via OpenFeign, saves the order, then publishes an `order-created` Kafka event; the consumer logs a notification (email/SMS in production).

## Services & endpoints
| Service | Endpoint | Description |
|---|---|---|
| customer-service | `POST /api/customers` | Create customer (201, validated) |
| customer-service | `GET /api/customers/{id}` | Get customer (404 JSON if missing) |
| order-service | `POST /api/orders` | Place order (201) |
| order-service | `GET /api/orders/{id}` | Get order |
| order-service | `GET /api/orders/customer/{customerId}` | Orders for a customer |

Sample:
```bash
curl -X POST localhost:8081/api/customers -H "Content-Type: application/json" \
  -d '{"name":"Asha","email":"asha@example.com","city":"Hyderabad"}'
curl -X POST localhost:8082/api/orders -H "Content-Type: application/json" \
  -d '{"customerId":1,"productName":"Phone","quantity":1,"totalAmount":999.0}'
# 201 {"order":{"id":1,"customerId":1,"productName":"Phone","quantity":1,"totalAmount":999.0,"status":"CREATED",...},"customerName":"Asha"}
```

## Schema
- `customers(id, name, email UNIQUE, city)`
- `orders(id, customer_id, product_name, quantity, total_amount, status, created_at)`

## Run & test
```bash
mvn test                 # H2 databases, Kafka/Feign mocked - no broker or MySQL needed
docker compose up --build  # MySQL + Zookeeper + Kafka + both services
```
Configuration is via environment variables (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `CUSTOMER_SERVICE_URL`, `KAFKA_BOOTSTRAP_SERVERS`) — no secrets in code. Postman collection: `postman/ecommerce-microservices.postman_collection.json`

## Author
Kolli Jureesh Babu — Java Backend Developer, Hyderabad.
