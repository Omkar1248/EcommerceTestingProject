-- ============================================================
-- Common QA Validation Queries
-- These are the type of queries a Test Engineer runs to verify
-- backend data integrity against what is shown on the UI.
-- ============================================================
USE ecommerce_test_db;

-- 1. Verify a specific user was registered correctly (used after TC01_RegisterUser)
SELECT * FROM Users WHERE email = 'omkar.qa@yopmail.com';

-- 2. Verify cart contents for a user match what UI shows (used after TC04_AddProductToCart)
SELECT u.full_name, p.product_name, c.quantity, p.price, (c.quantity * p.price) AS line_total
FROM Cart c
JOIN Users u ON c.user_id = u.user_id
JOIN Products p ON c.product_id = p.product_id
WHERE u.email = 'omkar.qa@yopmail.com';

-- 3. Verify total order amount matches sum of order items (data integrity check)
SELECT o.order_id,
       o.total_amount AS stored_total,
       SUM(oi.quantity * oi.price_at_purchase) AS calculated_total
FROM Orders o
JOIN Order_Items oi ON o.order_id = oi.order_id
GROUP BY o.order_id, o.total_amount
HAVING stored_total <> calculated_total;   -- returns rows ONLY if there's a mismatch (bug)

-- 4. Find out-of-stock products (to validate "Out of Stock" label appears correctly on UI)
SELECT product_name, stock_quantity FROM Products WHERE stock_quantity = 0;

-- 5. Check for duplicate user emails (should always return 0 rows if unique constraint works)
SELECT email, COUNT(*) AS occurrences
FROM Users
GROUP BY email
HAVING COUNT(*) > 1;

-- 6. Verify no order exists with a negative or zero amount (data sanity check)
SELECT * FROM Orders WHERE total_amount <= 0;

-- 7. Get order history for a specific user (used to validate "My Orders" page on UI)
SELECT o.order_id, o.order_date, o.total_amount, o.order_status
FROM Orders o
JOIN Users u ON o.user_id = u.user_id
WHERE u.email = 'omkar.qa@yopmail.com'
ORDER BY o.order_date DESC;
