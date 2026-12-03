# First Java CRUD – REST API

Spring Boot CRUD application for managing customers, with a REST API and a simple web interface that work on the same data.

- **Student ID:** 73705
- **Repository:** https://github.com/Wonkiest29/First-Java-CRUD-REST
- **Partner:** 71536 - https://github.com/Vladyslav-Khoroshun-71536/First-Java-CRUD-REST
- **Technologies:** Java 21, Spring Boot 4, Spring Web MVC, Spring Data JPA, Bean Validation, H2 database, Swagger UI (springdoc)


## Running the application

Requirements: JDK 21.

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

Or open the project in IntelliJ IDEA and run `FirstJavaCrudRestApplication`.

After start:

| Address | Description |
|---|---|
| http://localhost:8080/ | Web interface |
| http://localhost:8080/swagger-ui.html | Swagger UI |
| http://localhost:8080/h2-console | H2 console (JDBC URL: `jdbc:h2:mem:customersdb`, user: `sa`, no password) |

The application uses an in-memory H2 database. Three sample customers are loaded from `data.sql` on every start.

## Architecture

```
controller (api)  ->  service  ->  repository  ->  database (H2)
      |                  |
  DTO (request/response) mapper
```

- `customer/api` – `CustomerController`, REST endpoints
- `customer/api/request`, `customer/api/response` – DTOs exchanged as JSON
- `customer/service` – `CustomerService`, business logic
- `customer/repository` – `CustomerRepository`, Spring Data JPA
- `customer/domain` – `Customer` JPA entity (table `customers`)
- `customer/support` – mapper and `CustomerNotFoundException`
- `info` – `/api/info` endpoint
- `shared/support` – `GlobalExceptionHandler`, converts exceptions to HTTP error responses

## API endpoints

| Method | Endpoint | Description | Success status |
|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 OK |
| GET | `/api/customers/{id}` | Return a customer by ID | 200 OK |
| POST | `/api/customers` | Create a customer | 201 Created |
| PUT | `/api/customers/{id}` | Update a customer | 200 OK |
| DELETE | `/api/customers/{id}` | Delete a customer | 204 No Content |
| GET | `/api/customers?name=John` | Filter customers by first or last name (case-insensitive) | 200 OK |
| GET | `/api/info` | Application information | 200 OK |
| GET | `/api/customers/statistics` | Number of customers (implemented by partner) | 200 OK |

Error responses:

| Status | When |
|---|---|
| 400 Bad Request | Validation failed (empty name, invalid email), invalid JSON, ID is not a number |
| 404 Not Found | Customer with the given ID does not exist |

Error body example:

```json
{ "status": 404, "message": "Customer with id 999 not found" }
```

## Example requests

All requests are also available in `requests.http` (IntelliJ IDEA HTTP Client).

```bash
curl http://localhost:8080/api/customers

curl http://localhost:8080/api/customers/1

curl "http://localhost:8080/api/customers?name=John"

curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Maria","lastName":"Nowak","email":"maria.nowak@example.com"}'

curl -X PUT http://localhost:8080/api/customers/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"John","lastName":"Brown","email":"john.brown@example.com"}'

curl -X DELETE http://localhost:8080/api/customers/2

curl http://localhost:8080/api/info
```

Example response of `GET /api/info`:

```json
{ "studentId": "73705", "applicationName": "First Java CRUD REST", "version": "1.0.0" }
```

## Screenshots

Screenshots are stored in the [`doc`](doc) directory.

| Screenshot | Description |
|---|---|
| ![Spring Boot startup](doc/00-spring-boot-startup.png) | Spring Boot 4.0.1 startup with H2 database (`jdbc:h2:mem:customersdb`) |
| ![Running locally](doc/01-application-running-locally.png) | Application running locally (IntelliJ IDEA console) |
| ![Web interface](doc/02-web-interface.png) | Web interface working on the same data as the REST API |
| ![Swagger UI](doc/03-swagger-ui.png) | Swagger UI with all endpoints |
| ![API info](doc/04-api-info.png) | `GET /api/info` |
| ![GET by id](doc/05-get-customer-by-id-200.png) | `GET /api/customers/1` – 200 OK |
| ![Filter](doc/06-filter-customers-by-name.png) | `GET /api/customers?name=John` – filtering by first or last name |
| ![POST](doc/07-post-create-customer-201.png) | `POST /api/customers` – 201 Created |
| ![PUT](doc/08-put-update-customer-200.png) | `PUT /api/customers/1` – 200 OK |
| ![DELETE](doc/09-delete-customer-204.png) | `DELETE /api/customers/2` – 204 No Content |
| ![404](doc/10-error-customer-not-found-404.png) | `GET /api/customers/999` – 404 Not Found (error response) |

## Team collaboration (Pull Requests)

- Pull Request from my partner merged into this repository: TODO
- Pull Request I created in my partner's repository: TODO
