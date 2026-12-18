# Ticket API

API REST for a ticket handling system in Java Spring Boot.

## Functionalities
- Creation and ticket visualization.

## Architecture
- `java/com/seanandreini/ticket_api/controller/`: handles HTTP requests and returns JSONs
- `java/com/seanandreini/ticket_api/service/`: main logic
- `java/com/seanandreini/ticket_api/repository/`: database access with JPA
- `java/com/seanandreini/ticket_api/dto/`: objects for input and output

## How to run

Requirements: Java 21, Docker.

```bash
git clone https://github.com/seanandreini/ticket-api-spring.git
cd ticket-api-spring
docker compose up -d
./mvnw spring-boot:run
```

## Endpoint

| Method | Path | Description |
|--------|----------|-------------|
| GET | `/tickets` | Lists tickets |
| POST | `/createTicket` | Creates ticket |

Example:

```bash
curl -X POST http://localhost:8080/tickets \
  -H "Content-Type: application/json" \
  -d '{"title":"Printer does not work","description":"Printer gives an error","priority":2}'
```

Response:

```json
{"id":1,"title":"Printer does not work","description":"Printer gives an error","priority":2}
```

## Testing units
```bash
./mvnw test
```
