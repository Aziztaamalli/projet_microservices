# Microservices Platform with Spring Boot & Docker

A Spring Cloud microservices architecture made of 4 services, fully containerized with Docker Compose. It was built as a practical assignment (TP) for the SESAME ING4-C course. It demonstrates service discovery, declarative REST calls between services, an API gateway with automatic routing, and load balancing between several instances of the same service.

## Architecture

- **eureka-server** (port 8761): the service registry. Every other service registers here and finds its peers here.
- **candidat-service** (port 8081, runs as 2 instances): student management. Exposes its data through Spring Data REST.
- **gestion-reservation** (port 8082): reservation management. Calls candidat-service through OpenFeign, using the Eureka service name instead of a URL.
- **gateway** (port 9000): the single entry point. It builds its routes automatically from the services registered in Eureka.

## Tech stack

- Java 21
- Spring Boot 4.1.1
- Spring Cloud 2025.1.3 (Eureka, OpenFeign, Gateway WebFlux)
- H2 in-memory database
- Lombok
- Docker + Docker Compose

## Project structure

```
ms/
├── eurekaServer/          # Eureka server
├── firstms/               # candidat-service (student management)
├── gestion-reservation/   # reservation management
├── gateway/               # API gateway
├── docker-compose.yml     # orchestration
└── README.md
```

## Run the full stack

```bash
cd ms
docker compose up -d
```

Then open http://localhost:8761 to see the Eureka dashboard.

## Test endpoints

- `GET  http://localhost:8761`                                  — Eureka dashboard
- `GET  http://localhost:9000/actuator/gateway/routes`           — Gateway routes
- `GET  http://localhost:9000/candidat-service/candidats/1`      — Candidat through gateway
- `GET  http://localhost:9000/candidat-service/api/instance`     — Which instance answered (load balancing proof)
- `POST http://localhost:9000/gestion-reservation/reservations?studentId=1&yearUniv=2026-2027&startDate=2026-10-10&endDate=2026-10-20` — Create a reservation (triggers a Feign call internally)

## Highlights

- Multi-stage Dockerfiles for lightweight final images
- Healthcheck on Eureka so dependent services wait for it to be ready
- Automatic route generation via Spring Cloud Gateway Discovery Locator
- Round-robin load balancing between 2 instances of candidat-service, proven via the /api/instance endpoint
- All inter-service URLs resolved through Eureka (no hardcoded hosts)

## Author

Mohamed Aziz Taamali — ING4-C-S1, SESAME
