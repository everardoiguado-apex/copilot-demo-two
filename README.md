# Items Management RESTful API

A simple but complete RESTful API built with Spring Boot for managing items, featuring a layered architecture, H2 database, and OpenAPI/Swagger documentation.

## Features

- **Layered Architecture**: Controller → Service → Repository pattern
- **H2 In-Memory Database**: Easy setup without external database
- **Complete CRUD Operations**: Create, Read, Update, Delete items
- **Search Functionality**: Search items by name
- **OpenAPI/Swagger Documentation**: Interactive API documentation at `/swagger-ui.html`
- **Comprehensive Tests**: Integration tests using MockMvc
- **Auto-loaded Sample Data**: 8 sample items pre-loaded on startup

## Project Structure

```
src/main/java/org/example/
├── Main.java                    # Spring Boot application entry point
├── controller/
│   └── ItemController.java      # REST API endpoints
├── service/
│   └── ItemService.java         # Business logic layer
├── repository/
│   └── ItemRepository.java      # Data access layer
├── model/
│   └── Item.java                # Entity class
├── config/
│   └── OpenAPIConfig.java       # OpenAPI configuration
└── init/
    └── DataInitializer.java     # Sample data initialization

src/main/resources/
└── application.properties        # Configuration file

src/test/java/org/example/
└── ItemControllerTests.java     # Integration tests
```

## Prerequisites

- Java 17 or higher
- Gradle (using included gradlew)

## Getting Started

### 1. Build the Project

```bash
./gradlew build
```

### 2. Run the Application

```bash
./gradlew bootRun
```

The application will start at `http://localhost:8080`

### 3. Access the API Documentation

Open your browser and navigate to:
- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/api-docs`

### 4. Access H2 Console (Optional)

```
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (leave blank)
```

## API Endpoints

### Get All Items
```bash
GET /api/items
```

### Get Item by ID
```bash
GET /api/items/{id}
```

### Create New Item
```bash
POST /api/items
Content-Type: application/json

{
  "name": "Product Name",
  "description": "Product Description",
  "price": 99.99,
  "quantity": 10
}
```

### Update Item
```bash
PUT /api/items/{id}
Content-Type: application/json

{
  "name": "Updated Name",
  "description": "Updated Description",
  "price": 149.99,
  "quantity": 5
}
```

### Delete Item
```bash
DELETE /api/items/{id}
```

### Search Items by Name
```bash
GET /api/items/search?name=Laptop
```

## Example cURL Commands

```bash
# Get all items
curl http://localhost:8080/api/items

# Get item with ID 1
curl http://localhost:8080/api/items/1

# Create a new item
curl -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{
    "name": "New Product",
    "description": "A great product",
    "price": 79.99,
    "quantity": 30
  }'

# Update item with ID 1
curl -X PUT http://localhost:8080/api/items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Product",
    "description": "Updated description",
    "price": 89.99,
    "quantity": 25
  }'

# Delete item with ID 1
curl -X DELETE http://localhost:8080/api/items/1

# Search for items containing "Laptop"
curl http://localhost:8080/api/items/search?name=Laptop
```

## Running Tests

```bash
./gradlew test
```

Test coverage includes:
- Getting all items
- Creating new items
- Retrieving items by ID
- Updating items
- Deleting items
- Searching items by name

## Sample Data

The application automatically initializes with 8 sample items on startup:
- Laptop (1299.99)
- Mouse (29.99)
- Keyboard (99.99)
- Monitor (399.99)
- Headphones (199.99)
- USB Cable (12.99)
- External SSD (149.99)
- Webcam (59.99)

## Configuration

Configuration is managed in `src/main/resources/application.properties`:

```properties
# H2 Database
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=create-drop

# OpenAPI/Swagger
springdoc.swagger-ui.path=/swagger-ui.html
```

## Technologies Used

- **Spring Boot 3.2.4**: Framework for building the application
- **Spring Data JPA**: Data access layer
- **H2 Database**: In-memory relational database
- **SpringDoc OpenAPI 2.3.0**: OpenAPI/Swagger documentation
- **JUnit 5**: Testing framework
- **Gradle**: Build automation tool

## License

MIT License

