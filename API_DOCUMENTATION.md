# 📡 REST API Documentation

Complete API reference for the Order Tracking System.

## Base URL

```
http://localhost:8080/api
```

## Response Format

All responses are in JSON format.

### Success Response
```json
{
  "userId": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "Customer"
}
```

### Error Response
```json
{
  "timestamp": "2024-01-01T10:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "User not found with id: 1"
}
```

---

## 👥 User Endpoints

### 1. Create User

**POST** `/api/users`

Create a new user (customer or admin).

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "role": "Customer"
}
```

**Response:** `201 Created`
```json
{
  "userId": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "Customer",
  "joinDate": "2024-01-01T10:00:00"
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "role": "Customer"
  }'
```

---

### 2. Get All Users

**GET** `/api/users`

Retrieve all users in the system.

**Response:** `200 OK`
```json
[
  {
    "userId": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "role": "Customer",
    "joinDate": "2024-01-01T10:00:00"
  },
  {
    "userId": 2,
    "name": "Admin User",
    "email": "admin@example.com",
    "role": "Admin",
    "joinDate": "2024-01-01T11:00:00"
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8080/api/users
```

---

### 3. Get User by ID

**GET** `/api/users/{id}`

Retrieve a specific user by ID.

**Path Parameters:**
- `id` (integer) - User ID

**Response:** `200 OK`
```json
{
  "userId": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "Customer",
  "joinDate": "2024-01-01T10:00:00"
}
```

**cURL Example:**
```bash
curl http://localhost:8080/api/users/1
```

---

### 4. Update User

**PUT** `/api/users/{id}`

Update an existing user.

**Path Parameters:**
- `id` (integer) - User ID

**Request Body:**
```json
{
  "name": "John Updated",
  "email": "john.updated@example.com",
  "role": "Admin"
}
```

**Response:** `200 OK`
```json
{
  "userId": 1,
  "name": "John Updated",
  "email": "john.updated@example.com",
  "role": "Admin",
  "joinDate": "2024-01-01T10:00:00"
}
```

**cURL Example:**
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Updated",
    "email": "john.updated@example.com",
    "role": "Admin"
  }'
```

---

### 5. Delete User

**DELETE** `/api/users/{id}`

Delete a user from the system.

**Path Parameters:**
- `id` (integer) - User ID

**Response:** `204 No Content`

**cURL Example:**
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

---

## 📦 Order Endpoints

### 1. Create Order

**POST** `/api/orders`

Create a new order with items.

**Request Body:**
```json
{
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
}
```

**Response:** `201 Created`
```json
{
  "orderId": 1,
  "user": {
    "userId": 1,
    "name": "John Doe"
  },
  "orderDate": "2024-01-01T10:00:00",
  "totalAmount": 1050.99,
  "currentStatus": "Placed"
}
```

**cURL Example:**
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

---

### 2. Get All Orders

**GET** `/api/orders`

Retrieve all orders in the system.

**Response:** `200 OK`
```json
[
  {
    "orderId": 1,
    "user": {
      "userId": 1,
      "name": "John Doe"
    },
    "orderDate": "2024-01-01T10:00:00",
    "totalAmount": 999.99,
    "currentStatus": "Placed"
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8080/api/orders
```

---

### 3. Get Order by ID

**GET** `/api/orders/{id}`

Retrieve a specific order by ID.

**Path Parameters:**
- `id` (integer) - Order ID

**Response:** `200 OK`
```json
{
  "orderId": 1,
  "user": {
    "userId": 1,
    "name": "John Doe",
    "email": "john@example.com"
  },
  "orderDate": "2024-01-01T10:00:00",
  "totalAmount": 999.99,
  "currentStatus": "Shipped"
}
```

**cURL Example:**
```bash
curl http://localhost:8080/api/orders/1
```

---

### 4. Get Orders by User ID

**GET** `/api/orders/user/{id}`

Retrieve all orders for a specific user.

**Path Parameters:**
- `id` (integer) - User ID

**Response:** `200 OK`
```json
[
  {
    "orderId": 1,
    "orderDate": "2024-01-01T10:00:00",
    "totalAmount": 999.99,
    "currentStatus": "Delivered"
  },
  {
    "orderId": 2,
    "orderDate": "2024-01-02T14:30:00",
    "totalAmount": 549.50,
    "currentStatus": "Shipped"
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8080/api/orders/user/1
```

---

### 5. Get Order Items

**GET** `/api/orders/{id}/items`

Retrieve all items in a specific order.

**Path Parameters:**
- `id` (integer) - Order ID

**Response:** `200 OK`
```json
[
  {
    "orderItemId": 1,
    "productName": "Laptop",
    "quantity": 1,
    "price": 999.99
  },
  {
    "orderItemId": 2,
    "productName": "Mouse",
    "quantity": 2,
    "price": 25.50
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8080/api/orders/1/items
```

---

### 6. Get Order Status Logs

**GET** `/api/orders/{id}/status`

Retrieve the complete status history for an order.

**Path Parameters:**
- `id` (integer) - Order ID

**Response:** `200 OK`
```json
[
  {
    "logId": 4,
    "status": "Delivered",
    "updatedBy": {
      "userId": 1,
      "name": "Admin User"
    },
    "timestamp": "2024-01-05T16:00:00",
    "remarks": "Order delivered successfully"
  },
  {
    "logId": 3,
    "status": "Shipped",
    "updatedBy": {
      "userId": 1,
      "name": "Admin User"
    },
    "timestamp": "2024-01-03T10:00:00",
    "remarks": "Order shipped via FedEx"
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8080/api/orders/1/status
```

---

### 7. Update Order Status

**POST** `/api/orders/{id}/status`

Update the status of an order and create a status log entry.

**Path Parameters:**
- `id` (integer) - Order ID

**Request Body:**
```json
{
  "status": "Shipped",
  "updatedBy": 1,
  "remarks": "Order shipped via FedEx - Tracking: FX123456789"
}
```

**Valid Status Values:**
- `Placed`
- `Processed`
- `Shipped`
- `Delivered`
- `Cancelled`

**Response:** `200 OK`
```json
{
  "orderId": 1,
  "currentStatus": "Shipped",
  "orderDate": "2024-01-01T10:00:00",
  "totalAmount": 999.99
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8080/api/orders/1/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "Shipped",
    "updatedBy": 1,
    "remarks": "Order shipped via FedEx"
  }'
```

---

## 📊 Report Endpoints

### 1. Get Status Summary

**GET** `/api/reports/status-summary`

Get a summary count of orders grouped by status.

**Response:** `200 OK`
```json
{
  "Placed": 5,
  "Processed": 3,
  "Shipped": 8,
  "Delivered": 12,
  "Cancelled": 2
}
```

**cURL Example:**
```bash
curl http://localhost:8080/api/reports/status-summary
```

---

## 🔐 Data Validation

### User Validation
- `name`: Required, max 50 characters
- `email`: Required, valid email format, unique, max 100 characters
- `role`: Required, must be "Customer" or "Admin"

### Order Validation
- `userId`: Required, must exist in database
- `items`: Required, at least 1 item
- `totalAmount`: Auto-calculated from items

### Order Item Validation
- `productName`: Required, max 100 characters
- `quantity`: Required, must be > 0
- `price`: Required, must be >= 0

### Status Update Validation
- `status`: Required, must be valid status value
- `updatedBy`: Required, must exist in database
- `remarks`: Optional, max 255 characters

---

## 📝 Notes

1. **Timestamps**: All timestamps are in ISO 8601 format
2. **Decimal Values**: Prices use 2 decimal places
3. **Auto-increment IDs**: All entity IDs are auto-generated
4. **Cascading**: Deleting a user will delete all their orders
5. **Status Logs**: Created automatically when order status changes

---

## 🧪 Testing with Postman

Import this collection to test all endpoints:

1. Create a new Postman collection
2. Add requests for each endpoint above
3. Set base URL as environment variable: `{{baseUrl}} = http://localhost:8080/api`
4. Test the complete workflow:
   - Create users
   - Create orders
   - Update statuses
   - View reports

---

**For more information, see [README.md](README.md)**

