# Payment Service Backend

Spring Boot 3 REST API for DevOps/GKE learning. Java 21, Maven.

> This is a demo application. It simulates successful payments in memory. It does not process real payments, store card details, or connect to a payment gateway. Data is lost when the process restarts.

## Run locally

```bash
mvn spring-boot:run
```

API runs at `http://localhost:8080`.

## API

Create a simulated payment:

```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{"amount":499.00,"currency":"INR","description":"Demo order payment"}'
```

List payments:

```bash
curl http://localhost:8080/api/payments
```

Get one payment:

```bash
curl http://localhost:8080/api/payments/PAYMENT_ID
```

Health check:

```bash
curl http://localhost:8080/actuator/health
```

## Frontend CORS

By default, the API allows `http://localhost:5173`. Set `FRONTEND_ORIGIN` to the deployed frontend origin when running elsewhere.

## Build and test

```bash
mvn clean test
mvn clean package
```

## Build Docker image

```bash
docker build -t payment-service:local .
docker run --rm -p 8080:8080 payment-service:local
```
