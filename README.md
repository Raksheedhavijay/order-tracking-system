# 📦 Order Tracking System

A comprehensive E-Commerce Order Tracking System built with Spring Boot, MySQL, and Thymeleaf for managing orders, logging status changes, and tracking order progress.

## 🎯 Features

- **User Management**: Register and manage customers and administrators
- **Order Management**: Create, view, and track orders
- **Status Tracking**: Real-time order status updates (Placed → Processed → Shipped → Delivered → Cancelled)
- **Status Logs**: Complete history of all status changes with timestamps and remarks
- **Reports & Analytics**: Visual dashboard showing order status summary
- **RESTful API**: Complete REST API for programmatic access
- **Responsive UI**: Modern, user-friendly interface with HTML/CSS

## 🛠️ Tech Stack

- **Backend**: Spring Boot 3.2.0
- **Database**: MySQL 8.0+
- **Frontend**: Thymeleaf, HTML5, CSS3
- **Build Tool**: Maven
- **Java Version**: 17
- **Additional Libraries**: Lombok, Spring Data JPA, Spring Web

## 📋 Prerequisites

Before running this application, ensure you have:

1. **Java 17** or higher installed
2. **Maven 3.6+** installed
3. **MySQL 8.0+** installed and running
4. **Git** (optional, for cloning)

## 🚀 Getting Started

### 1. Database Setup

Create a MySQL database and user:

```sql
CREATE DATABASE ordertracking_db;
CREATE USER 'ordertracking_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON ordertracking_db.* TO 'ordertracking_user'@'localhost';
FLUSH PRIVILEGES;
```

### 2. Configure Database Connection

Edit `src/main/resources/application.properties` and update the database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ordertracking_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/order-tracking-system-1.0.0.jar
```

### 5. Access the Application

- **Web Interface**: http://localhost:8080
- **REST API**: http://localhost:8080/api

## 📊 Database Schema

### Tables

1. **users** - Stores user information (customers and admins)
2. **orders** - Stores order information
3. **order_items** - Stores products within orders
4. **order_status_logs** - Logs all status changes for orders

### Relationships

- Users → Orders: One-to-Many
- Orders → OrderItems: One-to-Many
- Orders → OrderStatusLogs: One-to-Many
- Users → OrderStatusLogs: One-to-Many (who updated)

## 🔌 REST API Endpoints

### User Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users` | Register new user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |

### Order Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders` | Create new order |
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{id}` | Get order by ID |
| GET | `/api/orders/user/{id}` | Get orders by user ID |
| GET | `/api/orders/{id}/items` | Get order items |
| GET | `/api/orders/{id}/status` | Get order status logs |
| POST | `/api/orders/{id}/status` | Update order status |

### Report Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/reports/status-summary` | Get order status summary |

## 📝 API Usage Examples

### Create a User

```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "role": "Customer"
  }'
```

### Create an Order

```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "items": [
      {
        "productName": "Laptop",
        "quantity": 1,
        "price": 999.99
      },
      {
        "productName": "Mouse",
        "quantity": 2,
        "price": 25.50
      }
    ]
  }'
```

### Update Order Status

```bash
curl -X POST http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "Shipped",
    "updatedBy": 1,
    "remarks": "Order shipped via FedEx"
  }'
```

## 🌐 Web Interface Pages

- **Home** (`/`) - Dashboard with quick links
- **Users** (`/users`) - User management
- **Orders** (`/orders`) - Order listing and management
- **Order Details** (`/orders/{id}`) - Detailed order view with status history
- **Reports** (`/reports`) - Analytics and status summary

## 📁 Project Structure

```
ordertracking/
├── src/
│   ├── main/
│   │   ├── java/com/ordertracking/
│   │   │   ├── controller/          # REST and Web Controllers
│   │   │   ├── service/              # Business Logic Layer
│   │   │   ├── repository/           # Data Access Layer
│   │   │   ├── model/                # Entity Classes
│   │   │   ├── dto/                  # Data Transfer Objects
│   │   │   └── OrderTrackingApplication.java
│   │   └── resources/
│   │       ├── static/css/           # CSS Stylesheets
│   │       ├── templates/            # Thymeleaf Templates
│   │       ├── application.properties
│   │       └── schema.sql
│   └── test/                         # Test Classes
├── pom.xml
└── README.md
```

## 🎨 Order Status Flow

```
Placed → Processed → Shipped → Delivered
   ↓         ↓          ↓          ↓
   └─────────→ Cancelled ←─────────┘
```

## 🔧 Configuration

Key configuration properties in `application.properties`:

- `server.port` - Application port (default: 8080)
- `spring.datasource.*` - Database connection settings
- `spring.jpa.hibernate.ddl-auto` - Database schema management (update/create/none)
- `spring.jpa.show-sql` - Show SQL queries in logs

## 🧪 Testing

Run tests with:

```bash
mvn test
```

## 📦 Building for Production

```bash
mvn clean package -DskipTests
```

The JAR file will be created in the `target/` directory.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is open source and available under the MIT License.

## 👥 Authors

- Order Tracking System Development Team

## 🆘 Support

For issues and questions:
- Create an issue in the repository
- Contact the development team

## 🔮 Future Enhancements

- Email notifications for status changes
- User authentication and authorization
- Advanced analytics and reporting
- Export functionality (PDF, Excel)
- Real-time notifications with WebSocket
- Mobile application support
- Integration with shipping providers

---

**Happy Order Tracking! 📦✨**

