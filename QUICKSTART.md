# 🚀 Quick Start Guide - Order Tracking System

This guide will help you get the Order Tracking System up and running in minutes.

## ⚡ Quick Setup (5 Minutes)

### Step 1: Install Prerequisites

Ensure you have installed:
- ✅ Java 17 or higher
- ✅ Maven 3.6+
- ✅ MySQL 8.0+

Check versions:
```bash
java -version
mvn -version
mysql --version
```

### Step 2: Setup MySQL Database

**Option A: Using MySQL Command Line**

```bash
# Login to MySQL
mysql -u root -p

# Create database and user
CREATE DATABASE ordertracking_db;
CREATE USER 'ordertracking_user'@'localhost' IDENTIFIED BY 'ordertracking123';
GRANT ALL PRIVILEGES ON ordertracking_db.* TO 'ordertracking_user'@'localhost';
FLUSH PRIVILEGES;
EXIT;
```

**Option B: Using MySQL Workbench**

1. Open MySQL Workbench
2. Connect to your MySQL server
3. Run the SQL commands from Option A

### Step 3: Configure Application

Edit `src/main/resources/application.properties`:

```properties
# Update these lines with your MySQL credentials
spring.datasource.username=ordertracking_user
spring.datasource.password=ordertracking123
```

**Note:** If using default root user, you can keep:
```properties
spring.datasource.username=root
spring.datasource.password=root
```

### Step 4: Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### Step 5: Access the Application

Open your browser and navigate to:
- **Web Interface**: http://localhost:8080
- **REST API**: http://localhost:8080/api

## 🎯 First Steps After Launch

### 1. Create Your First User

**Via Web Interface:**
1. Go to http://localhost:8080/users
2. Click "Add New User"
3. Fill in the form:
   - Name: Admin User
   - Email: admin@example.com
   - Role: Admin
4. Click "Save User"

**Via REST API:**
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Admin User",
    "email": "admin@example.com",
    "role": "Admin"
  }'
```

### 2. Create Your First Order

**Via Web Interface:**
1. Go to http://localhost:8080/orders
2. Click "Create New Order"
3. Select a customer
4. Add order items (product name, quantity, price)
5. Click "Place Order"

**Via REST API:**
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
      }
    ]
  }'
```

### 3. Update Order Status

**Via Web Interface:**
1. Go to http://localhost:8080/orders
2. Click "View Details" on an order
3. Click "Update Status"
4. Select new status and add remarks
5. Click "Update Status"

**Via REST API:**
```bash
curl -X POST http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "Processed",
    "updatedBy": 1,
    "remarks": "Order is being processed"
  }'
```

### 4. View Reports

Navigate to http://localhost:8080/reports to see:
- Order status summary
- Visual analytics
- Status breakdown

## 🔧 Troubleshooting

### Issue: Application won't start

**Error: "Access denied for user"**
- Check MySQL credentials in `application.properties`
- Ensure MySQL user has proper permissions

**Error: "Port 8080 already in use"**
- Change port in `application.properties`:
  ```properties
  server.port=8081
  ```

**Error: "Cannot connect to database"**
- Ensure MySQL is running: `sudo service mysql status`
- Check database exists: `SHOW DATABASES;`

### Issue: Tables not created

If tables are not automatically created:

1. Set in `application.properties`:
   ```properties
   spring.jpa.hibernate.ddl-auto=create
   ```

2. Or manually run `src/main/resources/schema.sql` in MySQL

### Issue: No sample data

To load sample data:

1. Set in `application.properties`:
   ```properties
   spring.jpa.hibernate.ddl-auto=create
   spring.sql.init.mode=always
   ```

2. Restart the application

## 📚 Common Tasks

### View All REST Endpoints

```bash
# Get all users
curl http://localhost:8080/api/users

# Get all orders
curl http://localhost:8080/api/orders

# Get order by ID
curl http://localhost:8080/api/orders/1

# Get order items
curl http://localhost:8080/api/orders/1/items

# Get order status logs
curl http://localhost:8080/api/orders/1/status

# Get status summary report
curl http://localhost:8080/api/reports/status-summary
```

### Reset Database

```bash
# Login to MySQL
mysql -u root -p

# Drop and recreate database
DROP DATABASE ordertracking_db;
CREATE DATABASE ordertracking_db;

# Restart application
mvn spring-boot:run
```

## 🎨 Customization

### Change Application Port

Edit `application.properties`:
```properties
server.port=9090
```

### Enable SQL Logging

Edit `application.properties`:
```properties
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### Change Database Name

Edit `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_db_name?createDatabaseIfNotExist=true
```

## 📞 Getting Help

- Check the main [README.md](README.md) for detailed documentation
- Review application logs in the console
- Check MySQL logs: `/var/log/mysql/error.log`

## ✅ Verification Checklist

- [ ] Java 17+ installed
- [ ] Maven installed
- [ ] MySQL running
- [ ] Database created
- [ ] Application properties configured
- [ ] Application builds successfully
- [ ] Application starts without errors
- [ ] Can access http://localhost:8080
- [ ] Can create users
- [ ] Can create orders
- [ ] Can update order status
- [ ] Can view reports

## 🎉 Success!

If you've completed all steps, you should now have a fully functional Order Tracking System!

**Next Steps:**
- Explore the web interface
- Try the REST API endpoints
- Create multiple orders and track their status
- View analytics in the reports section

---

**Need more help?** Check the [README.md](README.md) for comprehensive documentation.

