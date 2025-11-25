# Payment API – OpenAPI + Spring Boot + Hexagonal Architecture + Docker + PostgreSQL

## 📌 Project Overview

Payment API is a REST microservice built using **Spring Boot 3**, **Java 17**, **OpenAPI Generator**, and **Hexagonal Architecture**.  
It provides APIs to manage **payment orders**, including:

- Creating a new payment order  
- Retrieving a payment order by ID  
- Checking the status of a payment order  
- Retrieving orders by status  

This service is part of a **modernization effort**, migrating legacy **SOAP-based services** into lightweight, maintainable REST endpoints.

---

# 🧩 Context: Migration from SOAP to REST

The migration process involved analyzing SOAP operations, extracting domain behavior, and exposing them as modern REST endpoints.

### ✔ Use of OpenAPI Generator
- Automatic generation of DTOs and interfaces from `openapi.yaml`
- Configured with `interfaceOnly=true` to avoid coupled implementations

### ✔ Hexagonal Architecture
Structured into layers:

| Layer | Purpose |
|-------|----------|
| **domain** | Core business logic + domain entities |
| **application** | Services, mappers, DTOs |
| **infrastructure** | JPA repositories, PostgreSQL adapters |
| **controller** | REST interface adapters |

### ✔ Database Design
- New domain entity `PaymentOrderEntity`
- Domain service enforces business rules before persistence
- Repository abstracted behind domain interface

### ✔ Testing Strategy
- Unit tests with **JUnit 5**, **AssertJ**, **Mockito**
- JaCoCo used for coverage analysis
- REST controllers tested using **MockMvc**

---

# 🚀 Available REST Endpoints

## 1️⃣ Create Payment Order  
`POST /payment-orders/payment-orders`

### Request
```json
{
  "externalId": "EXT-123",
  "debtorIban": "EC12DEBTOR",
  "creditorIban": "EC98CREDITOR",
  "amount": 150.75,
  "currency": "USD",
  "remittanceInfo": "Invoice 001-123",
  "requestedExecutionDate": "2025-10-31"
}
```

### Response (201)
```json
{
  "paymentOrderId": "PO-7ab21f56",
  "status": "ACCEPTTED"
}
```

---

## 2️⃣ Get Payment Order by ID  
`GET /payment-orders/payment-orders/{paymentOrderId}`

### Response
```json
{
  "paymentOrderId": "PO-0001",
  "status": "ACCEPTED"
}
```

---

## 3️⃣ Get Payment Order Status  
`GET /payment-orders/payment-orders/{paymentOrderId}/status`

### Response
```json
{
  "paymentOrderId": "PO-0001",
  "status": "SETTLED",
  "lastUpdate": "2025-10-30T16:25:30Z"
}
```
# 🛰️ Actuator

| Purpose | Url |
|---------|---------|
| `Health status` | http://localhost:8080/actuator/health |
| `Metrics list` | http://localhost:8080/actuator/metrics |
| `Prometheus export` | http://localhost:8080/actuator/prometheus |



---

# 🛠 Running the Project Locally

### 1. Clone the repository
```bash
git clone <repository-url>
cd payment-api
```

### 2. Build the project
```bash
mvn clean package -DskipTests
```

### 3. Run locally
```bash
mvn spring-boot:run
```

### 4. Swagger UI
```
http://localhost:8080/swagger-ui/index.html
```

---

# 🧪 Running Unit Tests

### Run all tests
```bash
mvn test
```


# 📊 Test Coverage with JaCoCo

### Generate coverage report:
```bash
mvn clean test
```

### View report:
```
target/site/jacoco/index.html
```

---

# 🐳 Docker Deployment (Microservice + PostgreSQL)

## Dockerfile
```dockerfile
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY --from=builder /app/target/payment-api-1.0.0.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## docker-compose.yml

PostgreSQL mapped to port **5433** to avoid conflicts.

```yaml
version: "3.9"

services:

  postgres:
    image: postgres:15
    container_name: postgres-db
    restart: always
    environment:
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
      POSTGRES_DB: postgres
    ports:
      - "5433:5432"
    volumes:
      - pgdata:/var/lib/postgresql/data
    networks:
      - payment-net

  payment-api:
    build:
      context: .
      dockerfile: Dockerfile
    container_name: payment-api
    restart: always
    depends_on:
      - postgres
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/postgres
      SPRING_DATASOURCE_USERNAME: postgres
      SPRING_DATASOURCE_PASSWORD: postgres
      SPRING_JPA_HIBERNATE_DDL_AUTO: update
      SERVER_PORT: 8080
    ports:
      - "8080:8080"
    networks:
      - payment-net

volumes:
  pgdata:

networks:
  payment-net:
```

---

# ⚙ Environment Variables

| Variable | Purpose |
|---------|---------|
| `SPRING_DATASOURCE_URL` | JDBC URL to PostgreSQL |
| `SPRING_DATASOURCE_USERNAME` | Database user |
| `SPRING_DATASOURCE_PASSWORD` | Database password |
| `SPRING_JPA_HIBERNATE_DDL_AUTO` | Schema update strategy |
| `SERVER_PORT` | Exposed Spring Boot port |

---

# ▶ Starting Docker Environment

```bash
docker-compose up --build
```

---

# 🤖 AI Usage Documentation

AI (ChatGPT) assisted during the development process.

### ✔ AI Contributions
- Generated unit tests for DTOs, services, and controllers  
- Helped debug `jakarta.*` migration issues  
- Assisted in writing mapper logic for hexagonal architecture  
- Fixed ModelMapper injection and OpenAPI annotations  
- Generated Dockerfile and docker-compose YAML  
- Wrote Markdown documentation (this README)

### ✔ Prompts Examples
```
generate unit tests with Mockito for this service
create a docker compose for spring boot and postgres
why am I getting jakarta.validation errors?
generate a hexagonal mapper for my entity
```

### ✔ Correction
- The hexagonal architecture was changed, using the appropriate entities that JPA uses  
- The requests generated by OpenAAPI were corrected.
- The unit tests generated for Mockito were corrected. 


