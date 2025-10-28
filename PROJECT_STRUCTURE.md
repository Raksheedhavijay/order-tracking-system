# 📁 Project Structure

Complete directory structure and file organization for the Order Tracking System.

## Directory Tree

```
ordertracking/
├── src/
│   └── main/
│       ├── java/com/ordertracking/
│       │   ├── controller/
│       │   │   ├── OrderRestController.java      # REST API for orders
│       │   │   ├── ReportRestController.java     # REST API for reports
│       │   │   ├── UserRestController.java       # REST API for users
│       │   │   └── WebController.java            # Thymeleaf web controllers
│       │   ├── dto/
│       │   │   ├── OrderItemRequest.java         # DTO for order items
│       │   │   ├── OrderRequest.java             # DTO for order creation
│       │   │   └── StatusUpdateRequest.java      # DTO for status updates
│       │   ├── model/
│       │   │   ├── Order.java                    # Order entity
│       │   │   ├── OrderItem.java                # Order item entity
│       │   │   ├── OrderStatusLog.java           # Status log entity
│       │   │   └── User.java                     # User entity
│       │   ├── repository/
│       │   │   ├── OrderItemRepository.java      # Order item data access
│       │   │   ├── OrderRepository.java          # Order data access
│       │   │   ├── OrderStatusLogRepository.java # Status log data access
│       │   │   └── UserRepository.java           # User data access
│       │   ├── service/
│       │   │   ├── OrderService.java             # Order business logic
│       │   │   └── UserService.java              # User business logic
│       │   └── OrderTrackingApplication.java     # Main Spring Boot application
│       └── resources/
│           ├── static/
│           │   └── css/
│           │       └── style.css                 # Global CSS styles
│           ├── templates/
│           │   ├── index.html                    # Home page
│           │   ├── order-details.html            # Order details view
│           │   ├── order-form.html               # Create order form
│           │   ├── orders.html                   # Orders listing
│           │   ├── reports.html                  # Reports dashboard
│           │   ├── update-status.html            # Update status form
│           │   ├── user-form.html                # Create user form
│           │   └── users.html                    # Users listing
│           ├── application.properties            # Application configuration
│           ├── data.sql                          # Sample data (optional)
│           └── schema.sql                        # Database schema
├── .gitignore                                    # Git ignore rules
├── API_DOCUMENTATION.md                          # REST API documentation
├── pom.xml                                       # Maven configuration
├── PROJECT_STRUCTURE.md                          # This file
├── QUICKSTART.md                                 # Quick start guide
└── README.md                                     # Main documentation
```

## File Descriptions

### 📦 Root Files

| File | Description |
|------|-------------|
| `pom.xml` | Maven project configuration with dependencies |
| `README.md` | Main project documentation |
| `QUICKSTART.md` | Quick start guide for setup |
| `API_DOCUMENTATION.md` | Complete REST API reference |
| `PROJECT_STRUCTURE.md` | This file - project structure overview |
| `.gitignore` | Git ignore patterns |

### ☕ Java Source Files

#### Controllers (`src/main/java/com/ordertracking/controller/`)

| File | Purpose | Endpoints |
|------|---------|-----------|
| `UserRestController.java` | User REST API | `/api/users/*` |
| `OrderRestController.java` | Order REST API | `/api/orders/*` |
| `ReportRestController.java` | Reports REST API | `/api/reports/*` |
| `WebController.java` | Web UI controllers | `/`, `/users`, `/orders`, `/reports` |

#### Models/Entities (`src/main/java/com/ordertracking/model/`)

| File | Database Table | Description |
|------|----------------|-------------|
| `User.java` | `users` | User entity (Customer/Admin) |
| `Order.java` | `orders` | Order entity |
| `OrderItem.java` | `order_items` | Order item entity |
| `OrderStatusLog.java` | `order_status_logs` | Status change log entity |

#### Repositories (`src/main/java/com/ordertracking/repository/`)

| File | Purpose |
|------|---------|
| `UserRepository.java` | User data access layer |
| `OrderRepository.java` | Order data access layer |
| `OrderItemRepository.java` | Order item data access layer |
| `OrderStatusLogRepository.java` | Status log data access layer |

#### Services (`src/main/java/com/ordertracking/service/`)

| File | Purpose |
|------|---------|
| `UserService.java` | User business logic |
| `OrderService.java` | Order business logic |

#### DTOs (`src/main/java/com/ordertracking/dto/`)

| File | Purpose |
|------|---------|
| `OrderRequest.java` | Request DTO for creating orders |
| `OrderItemRequest.java` | Request DTO for order items |
| `StatusUpdateRequest.java` | Request DTO for status updates |

### 🌐 Frontend Files

#### HTML Templates (`src/main/resources/templates/`)

| File | Route | Description |
|------|-------|-------------|
| `index.html` | `/` | Home page with dashboard |
| `users.html` | `/users` | User listing page |
| `user-form.html` | `/users/new` | Create user form |
| `orders.html` | `/orders` | Order listing page |
| `order-form.html` | `/orders/new` | Create order form |
| `order-details.html` | `/orders/{id}` | Order details with status history |
| `update-status.html` | `/orders/{id}/update-status` | Update order status form |
| `reports.html` | `/reports` | Reports and analytics dashboard |

#### CSS Styles (`src/main/resources/static/css/`)

| File | Purpose |
|------|---------|
| `style.css` | Global styles for all pages |

### ⚙️ Configuration Files

#### Application Configuration (`src/main/resources/`)

| File | Purpose |
|------|---------|
| `application.properties` | Spring Boot configuration |
| `schema.sql` | Database schema creation script |
| `data.sql` | Sample data insertion script (optional) |

## Technology Stack by Layer

### Backend Layer
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **ORM**: Spring Data JPA / Hibernate
- **Database**: MySQL 8.0+
- **Build Tool**: Maven

### Frontend Layer
- **Template Engine**: Thymeleaf
- **Markup**: HTML5
- **Styling**: CSS3
- **JavaScript**: Vanilla JS (for dynamic forms)

### Data Layer
- **Database**: MySQL
- **Connection Pool**: HikariCP (default)
- **Migration**: Hibernate DDL Auto

## Design Patterns Used

1. **MVC Pattern**: Model-View-Controller architecture
2. **Repository Pattern**: Data access abstraction
3. **Service Layer Pattern**: Business logic separation
4. **DTO Pattern**: Data transfer objects for API
5. **Dependency Injection**: Spring IoC container

## Package Organization

```
com.ordertracking
├── controller      # Presentation layer (REST + Web)
├── service         # Business logic layer
├── repository      # Data access layer
├── model           # Domain entities
└── dto             # Data transfer objects
```

## Database Schema

### Entity Relationships

```
User (1) ──────< (N) Order
                      │
                      ├──< (N) OrderItem
                      └──< (N) OrderStatusLog
                                    │
User (1) ──────< (N) OrderStatusLog (updatedBy)
```

### Tables

1. **users**: User information
2. **orders**: Order information
3. **order_items**: Products in orders
4. **order_status_logs**: Status change history

## API Architecture

### REST Endpoints Structure

```
/api
├── /users
│   ├── GET     /           # List all users
│   ├── POST    /           # Create user
│   ├── GET     /{id}       # Get user by ID
│   ├── PUT     /{id}       # Update user
│   └── DELETE  /{id}       # Delete user
├── /orders
│   ├── GET     /           # List all orders
│   ├── POST    /           # Create order
│   ├── GET     /{id}       # Get order by ID
│   ├── GET     /user/{id}  # Get orders by user
│   ├── GET     /{id}/items # Get order items
│   ├── GET     /{id}/status # Get status logs
│   └── POST    /{id}/status # Update status
└── /reports
    └── GET     /status-summary # Get status summary
```

## Build Output

After building with `mvn clean package`:

```
target/
├── classes/                           # Compiled classes
├── generated-sources/                 # Generated code
├── maven-archiver/                    # Maven metadata
├── maven-status/                      # Build status
└── order-tracking-system-1.0.0.jar   # Executable JAR
```

## Configuration Profiles

The application supports different profiles:

- **Default**: Development mode
- **Production**: Set `spring.profiles.active=prod`

## Key Dependencies

| Dependency | Version | Purpose |
|------------|---------|---------|
| Spring Boot Starter Web | 3.2.0 | Web framework |
| Spring Boot Starter Data JPA | 3.2.0 | Database access |
| Spring Boot Starter Thymeleaf | 3.2.0 | Template engine |
| MySQL Connector | Latest | MySQL driver |
| Lombok | Latest | Reduce boilerplate |
| Spring Boot DevTools | 3.2.0 | Development tools |

## Static Resources

All static resources are served from:
- CSS: `/static/css/`
- JavaScript: `/static/js/` (if added)
- Images: `/static/images/` (if added)

## Template Resolution

Thymeleaf templates:
- Location: `src/main/resources/templates/`
- Extension: `.html`
- URL mapping: Direct (e.g., `/users` → `users.html`)

## Development Workflow

1. **Model** → Define entities
2. **Repository** → Create data access
3. **Service** → Implement business logic
4. **Controller** → Create REST/Web endpoints
5. **Template** → Design UI (for web)
6. **Test** → Verify functionality

## Deployment Structure

For production deployment:

```
ordertracking/
├── order-tracking-system-1.0.0.jar
├── application.properties (external)
└── logs/ (created at runtime)
```

---

**For detailed setup instructions, see [QUICKSTART.md](QUICKSTART.md)**

**For API documentation, see [API_DOCUMENTATION.md](API_DOCUMENTATION.md)**

