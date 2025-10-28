-- Create Database
CREATE DATABASE IF NOT EXISTS ordertracking_db;
USE ordertracking_db;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    role VARCHAR(20) NOT NULL,
    join_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Orders Table
CREATE TABLE IF NOT EXISTS orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10,2) NOT NULL,
    current_status VARCHAR(20) NOT NULL DEFAULT 'Placed',
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Order Items Table
CREATE TABLE IF NOT EXISTS order_items (
    order_item_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    quantity INT NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE
);

-- Order Status Logs Table
CREATE TABLE IF NOT EXISTS order_status_logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    status VARCHAR(20) NOT NULL,
    updated_by INT NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    remarks VARCHAR(255),
    FOREIGN KEY (order_id) REFERENCES orders(order_id) ON DELETE CASCADE,
    FOREIGN KEY (updated_by) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Insert Sample Data
-- Sample Users
INSERT INTO users (name, email, role) VALUES 
('Admin User', 'admin@ordertracking.com', 'Admin'),
('John Doe', 'john.doe@example.com', 'Customer'),
('Jane Smith', 'jane.smith@example.com', 'Customer');

-- Sample Orders
INSERT INTO orders (user_id, total_amount, current_status) VALUES 
(2, 299.99, 'Placed'),
(3, 149.50, 'Shipped');

-- Sample Order Items
INSERT INTO order_items (order_id, product_name, quantity, price) VALUES 
(1, 'Laptop', 1, 299.99),
(2, 'Wireless Mouse', 2, 24.75),
(2, 'USB Cable', 1, 100.00);

-- Sample Status Logs
INSERT INTO order_status_logs (order_id, status, updated_by, remarks) VALUES 
(1, 'Placed', 2, 'Order placed successfully'),
(2, 'Placed', 3, 'Order placed successfully'),
(2, 'Processed', 1, 'Order is being processed'),
(2, 'Shipped', 1, 'Order shipped via FedEx');

