# Book CRUD Application

A Spring Boot REST API for managing books with full CRUD operations, containerized with Docker and deployable to Kubernetes via Helm.

## Tech Stack

- **Java 17** with **Spring Boot 3.2**
- **Spring Data JPA** for persistence
- **H2** (development) / **PostgreSQL** (production) database
- **Maven** for build management
- **Checkstyle** for code quality
- **Docker** for containerization
- **Helm** for Kubernetes deployment
- **GitHub Actions** for CI/CD

## API Endpoints

| Method | Endpoint                      | Description              |
|--------|-------------------------------|--------------------------|
| GET    | `/api/books`                  | Get all books            |
| GET    | `/api/books/{id}`             | Get a book by ID         |
| POST   | `/api/books`                  | Create a new book        |
| PUT    | `/api/books/{id}`             | Update a book            |
| DELETE | `/api/books/{id}`             | Delete a book            |
| GET    | `/api/books/search/author`    | Search books by author   |
| GET    | `/api/books/search/title`     | Search books by title    |

## Prerequisites

- JDK 17+
- Maven 3.8+ (or use the included Maven Wrapper)
- Docker (for containerized builds)
- Helm 3+ and kubectl (for Kubernetes deployment)

## Local Development

### Run with Maven

```bash
./mvnw spring-boot:run
```

The app starts on `http://localhost:8080` with an H2 in-memory database.  
Access the H2 console at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:booksdb`).

### Run Tests

```bash
./mvnw clean verify
```

### Run Checkstyle

```bash
./mvnw checkstyle:check
```

## Docker

### Build

```bash
docker build -t book-crud-app .
```

### Run

```bash
docker run -p 8080:8080 book-crud-app
```

### Run with PostgreSQL (production profile)

```bash
docker run -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e DATABASE_URL=jdbc:postgresql://host:5432/booksdb \
  -e DATABASE_USERNAME=postgres \
  -e DATABASE_PASSWORD=secret \
  book-crud-app
```

## Helm Deployment

### Install / Upgrade

```bash
helm upgrade --install book-crud-app ./helm/book-crud-app \
  --namespace <YOUR_NAMESPACE> \
  --set image.repository=<YOUR_REGISTRY>/book-crud-app \
  --set image.tag=<IMAGE_TAG> \
  --set env.DATABASE_URL=jdbc:postgresql://<DB_HOST>:5432/booksdb \
  --set env.DATABASE_USERNAME=<DB_USER> \
  --set env.DATABASE_PASSWORD=<DB_PASSWORD>
```

### Uninstall

```bash
helm uninstall book-crud-app --namespace <YOUR_NAMESPACE>
```

## CI/CD Pipeline

The GitHub Actions workflow (`.github/workflows/ci-cd.yml`) runs:

1. **Lint** - Checkstyle code quality checks
2. **Build & Test** - Maven build with unit tests
3. **Docker Build & Push** - Multi-stage Docker build, pushed to registry (main branch only)
4. **Deploy** - Helm deployment to Kubernetes (main branch only)

### Required GitHub Secrets

| Secret              | Description                                      |
|---------------------|--------------------------------------------------|
| `DOCKER_USERNAME`   | Docker registry username                         |
| `DOCKER_PASSWORD`   | Docker registry password or token                |
| `KUBE_CONFIG`       | Base64-encoded kubeconfig file                   |
| `DATABASE_URL`      | PostgreSQL JDBC connection URL                   |
| `DATABASE_USERNAME` | Database username                                |
| `DATABASE_PASSWORD` | Database password                                |

### Environment Variables to Configure

In `.github/workflows/ci-cd.yml`, replace the following placeholders:

| Variable               | Description                              |
|------------------------|------------------------------------------|
| `DOCKER_REGISTRY`      | Your Docker registry (e.g., `ghcr.io/org`) |
| `KUBE_NAMESPACE`       | Target Kubernetes namespace              |

In `helm/book-crud-app/values.yaml`, replace:

| Placeholder                    | Description                           |
|--------------------------------|---------------------------------------|
| `<YOUR_DOCKER_REGISTRY>`       | Docker image registry                 |
| `<YOUR_REGISTRY_PULL_SECRET>`  | Kubernetes image pull secret name     |
| `<YOUR_APP_DOMAIN>`            | Application domain for ingress        |
| `<YOUR_TLS_SECRET_NAME>`       | TLS certificate secret name           |
| `<DB_HOST>`                    | PostgreSQL host                       |
| `<DB_USERNAME>`                | PostgreSQL username                   |
| `<DB_PASSWORD>`                | PostgreSQL password                   |

## Sample Request

```bash
# Create a book
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "isbn": "978-0132350884",
    "publicationYear": 2008,
    "description": "A handbook of agile software craftsmanship"
  }'
```

## License

This project is licensed under the MIT License.
