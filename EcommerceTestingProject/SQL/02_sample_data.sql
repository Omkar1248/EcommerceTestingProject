-- ============================================================
-- Sample Test Data - used to set up known preconditions
-- before running manual or automated test cases
-- ============================================================
USE ecommerce_test_db;

INSERT INTO Users (full_name, email, password, phone_number) VALUES
('Omkar QA', 'omkar.qa@yopmail.com', 'Test@1234', '9876543210'),
('Test User Two', 'testuser2@yopmail.com', 'Test@5678', '9876500000');

INSERT INTO Products (product_name, brand, category, price, stock_quantity) VALUES
('Men Tshirt', 'Polo', 'Men', 500.00, 50),
('Sleeveless Dress', 'H&M', 'Women', 1000.00, 30),
('Stylish Jeans', 'Levis', 'Men', 1500.00, 20),
('Winter Top', 'Zara', 'Women', 800.00, 0);   -- kept 0 stock to test out-of-stock scenario

INSERT INTO Cart (user_id, product_id, quantity) VALUES
(1, 1, 2),
(1, 2, 1);

INSERT INTO Orders (user_id, total_amount, order_status) VALUES
(1, 2000.00, 'PLACED');

INSERT INTO Order_Items (order_id, product_id, quantity, price_at_purchase) VALUES
(1, 1, 2, 500.00),
(1, 2, 1, 1000.00);
