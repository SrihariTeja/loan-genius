# LoanGenius AI Platform

LoanGenius is an enterprise-grade Java 17, Spring Boot 3 microservices platform for banking loan processing. It is built using a Maven multi-module architecture with the following modules:

- `common-lib`: shared DTOs, exceptions, audit logging, and cross-cutting concerns.
- `api-gateway`: Spring Cloud Gateway with JWT validation and routing.
- `auth-service`: authentication service with Spring Security, JWT, OAuth2 support, and MySQL persistence.
- `loan-service`: loan application processing with JPA, Kafka event publishing, Redis caching, and circuit breaker support.
- `document-service`: loan document metadata persistence.
- `ai-service`: AI orchestration service using Gemini-compatible HTTP integration.
- `notification-service`: Kafka-driven notification processing.
- `search-service`: Apache Solr-based loan search indexing and query.

## Key Features

- Java 17, Spring Boot 3, Spring Security, OAuth2, JWT
- Spring Data JPA with MySQL
- Apache Kafka event streaming
- Redis caching for loan retrieval
- Apache Solr for search indexing
- Spring AI-compatible Gemini API client
- Circuit breaker via Resilience4j
- Docker multi-stage builds and Docker Compose orchestration
- Kubernetes manifests for deployment
- Jenkins pipeline automation
- Swagger API documentation
- Unit tests using JUnit 5 and Mockito

## Project Structure

Root directory contains:

- `pom.xml` - parent Maven project
- `docker-compose.yml` - container orchestration for local development
- `Jenkinsfile` - CI pipeline
- `k8s/` - Kubernetes deployment manifests
- `api-docs/swagger.yaml` - OpenAPI documentation

Each service contains its own Maven module and `Dockerfile`.

## Local Development

1. Install Java 17 and Maven.
2. From the project root, run:
   ```bash
   mvn clean package
   ```
3. Start infrastructure and services with Docker Compose:
   ```bash
   docker compose up --build
   ```
4. Access the gateway at `http://localhost:8080`.

## Kubernetes Deployment

Apply the namespace and manifests:

```bash
kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/deployments.yaml
```

## CI Pipeline

The provided `Jenkinsfile` performs:

- Maven build
- Unit test execution
- Docker image builds
- Artifact archiving

## API Documentation

OpenAPI specification is available at `api-docs/swagger.yaml`.

## Notes

- Replace sample secrets with secure values in production.
- Ensure MySQL, Redis, Kafka, and Solr are reachable from containerized services.
- The AI service uses a Gemini API endpoint configured in `ai-service/src/main/resources/application.yml`.
