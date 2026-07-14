-- ============================================================
-- Ecommerce Application - Backend Database Schema
-- Purpose: Used by the QA team to validate that data displayed
-- on the UI matches what is actually stored in the database
-- (backend / database testing), and to set up test data quickly.
-- ============================================================

CREATE DATABASE IF NOT EXISTS ecommerce_test_db;
USE ecommerce_test_db;

-- ---------------------------
-- Table: Users
-- ---------------------------
CREATE TABLE Users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15),
    created_date DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- ---------------------------
-- Table: Products
-- ---------------------------
CREATE TABLE Products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(150) NOT NULL,
    brand VARCHAR(50),
    category VARCHAR(50),
    price DECIMAL(10,2) NOT NULL,
    stock_quantity INT DEFAULT 0
);

-- ---------------------------
-- Table: Cart
-- ---------------------------
CREATE TABLE Cart (
    cart_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    added_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES Users(user_id),
    FOREIGN KEY (product_id) REFERENCES Products(product_id)
);

-- ---------------------------
-- Table: Orders
-- ---------------------------
CREATE TABLE Orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    order_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10,2) NOT NULL,
    order_status VARCHAR(30) DEFAULT 'PLACED',
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
);

-- ---------------------------
-- Table: Order_Items
-- ---------------------------
CREATE TABLE Order_Items (
    order_item_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    price_at_purchase DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES Orders(order_id),
    FOREIGN KEY (product_id) REFERENCES Products(product_id)
);
