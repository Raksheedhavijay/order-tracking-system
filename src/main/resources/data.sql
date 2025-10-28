-- Sample Data for Order Tracking System
-- This file will be executed automatically by Spring Boot if spring.jpa.hibernate.ddl-auto is set to 'create' or 'create-drop'

-- Insert Sample Users
INSERT INTO users (name, email, role, join_date) VALUES 
('Admin User', 'admin@ordertracking.com', 'Admin', NOW()),
('John Doe', 'john.doe@example.com', 'Customer', NOW()),
('Jane Smith', 'jane.smith@example.com', 'Customer', NOW()),
('Bob Johnson', 'bob.johnson@example.com', 'Customer', NOW()),
('Alice Williams', 'alice.williams@example.com', 'Admin', NOW());

-- Insert Sample Orders
INSERT INTO orders (user_id, order_date, total_amount, current_status) VALUES 
(2, NOW() - INTERVAL 5 DAY, 1299.99, 'Delivered'),
(3, NOW() - INTERVAL 3 DAY, 549.50, 'Shipped'),
(4, NOW() - INTERVAL 1 DAY, 89.99, 'Processed'),
(2, NOW(), 199.99, 'Placed'),
(3, NOW() - INTERVAL 7 DAY, 450.00, 'Cancelled');

-- Insert Sample Order Items
-- Order 1 Items
INSERT INTO order_items (order_id, product_name, quantity, price) VALUES 
(1, 'MacBook Pro 14"', 1, 1299.99);

-- Order 2 Items
INSERT INTO order_items (order_id, product_name, quantity, price) VALUES 
(2, 'iPhone 15 Pro', 1, 499.99),
(2, 'AirPods Pro', 1, 49.51);

-- Order 3 Items
INSERT INTO order_items (order_id, product_name, quantity, price) VALUES 
(3, 'Wireless Keyboard', 1, 59.99),
(3, 'Wireless Mouse', 1, 30.00);

-- Order 4 Items
INSERT INTO order_items (order_id, product_name, quantity, price) VALUES 
(4, 'USB-C Cable', 2, 19.99),
(4, 'Phone Case', 1, 160.01);

-- Order 5 Items
INSERT INTO order_items (order_id, product_name, quantity, price) VALUES 
(5, 'Laptop Stand', 1, 450.00);

-- Insert Sample Status Logs
-- Order 1 Status Logs (Delivered)
INSERT INTO order_status_logs (order_id, status, updated_by, timestamp, remarks) VALUES 
(1, 'Placed', 2, NOW() - INTERVAL 5 DAY, 'Order placed successfully'),
(1, 'Processed', 1, NOW() - INTERVAL 4 DAY, 'Order is being processed'),
(1, 'Shipped', 1, NOW() - INTERVAL 3 DAY, 'Order shipped via FedEx - Tracking: FX123456789'),
(1, 'Delivered', 1, NOW() - INTERVAL 1 DAY, 'Order delivered successfully');

-- Order 2 Status Logs (Shipped)
INSERT INTO order_status_logs (order_id, status, updated_by, timestamp, remarks) VALUES 
(2, 'Placed', 3, NOW() - INTERVAL 3 DAY, 'Order placed successfully'),
(2, 'Processed', 1, NOW() - INTERVAL 2 DAY, 'Payment verified, processing order'),
(2, 'Shipped', 5, NOW() - INTERVAL 1 DAY, 'Order shipped via UPS - Tracking: UPS987654321');

-- Order 3 Status Logs (Processed)
INSERT INTO order_status_logs (order_id, status, updated_by, timestamp, remarks) VALUES 
(3, 'Placed', 4, NOW() - INTERVAL 1 DAY, 'Order placed successfully'),
(3, 'Processed', 1, NOW() - INTERVAL 12 HOUR, 'Order is being prepared for shipment');

-- Order 4 Status Logs (Placed)
INSERT INTO order_status_logs (order_id, status, updated_by, timestamp, remarks) VALUES 
(4, 'Placed', 2, NOW(), 'Order placed successfully');

-- Order 5 Status Logs (Cancelled)
INSERT INTO order_status_logs (order_id, status, updated_by, timestamp, remarks) VALUES 
(5, 'Placed', 3, NOW() - INTERVAL 7 DAY, 'Order placed successfully'),
(5, 'Cancelled', 3, NOW() - INTERVAL 6 DAY, 'Customer requested cancellation');

