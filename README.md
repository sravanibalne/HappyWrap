# Spring Boot REST API

A complete Spring Boot Maven project with a layered architecture (Controller, Service, Repository, Entity layers) for building REST APIs.

## Project Structure

```
src/
├── main/
│   ├── java/com/example/api/
│   │   ├── RestApiApplication.java          # Main application entry point
│   │   ├── controller/
│   │   │   └── ProductController.java       # REST API endpoints
│   │   ├── service/
│   │   │   └── ProductService.java          # Business logic
│   │   ├── repository/
│   │   │   └── ProductRepository.java       # Database access
│   │   ├── entity/
│   │   │   └── Product.java                 # JPA entity
│   │   └── dto/
│   │       └── ProductDTO.java              # Data transfer object
│   └── resources/
│       └── application.properties           # Application configuration
└── test/
    └── java/com/example/api/
```

## Architecture Layers

### 1. **Controller Layer** (`controller/`)
- Handles HTTP requests and responses
- Exposes REST API endpoints
- Communicates with the Service layer

### 2. **Service Layer** (`service/`)
- Contains business logic
- Handles validation and data processing
- Manages transactions
- Communicates between Controller and Repository layers

### 3. **Repository Layer** (`repository/`)
- Provides data access abstraction using Spring Data JPA
- Handles database operations (CRUD)
- Extends `JpaRepository` for out-of-the-box functionality

### 4. **Entity Layer** (`entity/`)
- Represents database tables as Java objects
- Contains JPA annotations for ORM mapping
- Defines relationships and constraints

### 5. **DTO Layer** (`dto/`)
- Data Transfer Objects for request/response payloads
- Decouples API contracts from internal entity models
- Used for data validation and transformation

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (in-memory, for development)
- **Lombok** (reduce boilerplate code)
- **Maven** (build tool)

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.8+
- Git

### Installation

1. Clone or navigate to the project directory:
```bash
cd HappyWrap
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Products API

#### Get All Products
```
GET /api/products
```

#### Get Product by ID
```
GET /api/products/{id}
```

#### Get Product by SKU
```
GET /api/products/sku/{sku}
```

#### Create Product
```
POST /api/products
Content-Type: application/json

{
  "sku": "PROD001",
  "name": "Product Name",
  "description": "Product description",
  "price": 99.99,
  "quantity": 100
}
```

#### Update Product
```
PUT /api/products/{id}
Content-Type: application/json

{
  "sku": "PROD001",
  "name": "Updated Name",
  "description": "Updated description",
  "price": 109.99,
  "quantity": 50
}
```

#### Delete Product
```
DELETE /api/products/{id}
```

## Database Access

H2 Database Console: `http://localhost:8080/h2-console`

**Default Credentials:**
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (leave blank)

## Configuration

Edit `src/main/resources/application.properties` to customize:

- **Server Port:** `server.port`
- **Database URL:** `spring.datasource.url`
- **Hibernate DDL:** `spring.jpa.hibernate.ddl-auto`
- **Logging Level:** `logging.level.*`

## Building and Testing

### Build the Project
```bash
mvn clean build
```

### Run Tests
```bash
mvn test
```

### Package as JAR
```bash
mvn package
```

## Development Workflow

1. **Modify Entities** → Update `entity/` classes
2. **Update Repository** → Add custom query methods in `repository/` interfaces
3. **Enhance Service** → Add business logic in `service/` classes
4. **Expose Endpoints** → Add routes in `controller/` classes
5. **Create DTOs** → Define request/response objects in `dto/`

## Extending the Project

### Adding a New Entity

1. Create a new entity class in `entity/`
2. Create a repository interface in `repository/`
3. Create a service class in `service/`
4. Create a controller class in `controller/`
5. Create DTOs in `dto/`

### Example: Adding User Entity

```java
// src/main/java/com/example/api/entity/User.java
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String email;
    // ... other fields
}
```

## Common Issues

### Issue: Database not initializing
**Solution:** Ensure `spring.jpa.hibernate.ddl-auto=create-drop` is set in `application.properties`

### Issue: Port already in use
**Solution:** Change the port in `application.properties`:
```properties
server.port=8081
```

### Issue: Lombok annotations not working
**Solution:** Ensure IDE has Lombok plugin installed and annotation processing is enabled

## Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Project Lombok](https://projectlombok.org/)
- [H2 Database](https://www.h2database.com/)

## License

This project is open source and available for educational purposes.
