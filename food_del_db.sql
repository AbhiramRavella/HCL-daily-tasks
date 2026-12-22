-- Create Database
CREATE DATABASE food_del_db;

-- Use Database
USE food_del_db;

-- Customers Table
CREATE TABLE customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL,
    city VARCHAR(50) NOT NULL
);

-- Restaurants Table
CREATE TABLE restaurants (
    restaurant_id INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_name VARCHAR(100) NOT NULL,
    city VARCHAR(50) NOT NULL
);

-- Menu Items Table
CREATE TABLE menu_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    restaurant_id INT NOT NULL,
    item_name VARCHAR(100) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    
    CONSTRAINT fk_menu_restaurant
    FOREIGN KEY (restaurant_id)
    REFERENCES restaurants(restaurant_id)
);

-- Orders Table
CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    restaurant_id INT NOT NULL,
    order_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_orders_customer
    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id),

    CONSTRAINT fk_orders_restaurant
    FOREIGN KEY (restaurant_id)
    REFERENCES restaurants(restaurant_id)
);

-- Order Items Table
CREATE TABLE order_items (
    order_id INT NOT NULL,
    item_id INT NOT NULL,
    quantity INT NOT NULL,

    PRIMARY KEY (order_id, item_id),

    CONSTRAINT fk_orderitems_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id),

    CONSTRAINT fk_orderitems_item
    FOREIGN KEY (item_id)
    REFERENCES menu_items(item_id)
);

-- Payments Table
CREATE TABLE payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL UNIQUE,
    payment_method VARCHAR(40) NOT NULL,
    payment_status VARCHAR(40) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,

    CONSTRAINT fk_payments_order
    FOREIGN KEY (order_id)
    REFERENCES orders(order_id)
);

INSERT INTO customers (customer_name, phone, city) VALUES
('Customer 1', '0000000000', 'Hyderabad'),
('Customer 2', '0000000000', 'Vijayawada'),
('Customer 3', '0000000000', 'Bengaluru'),
('Customer 4', '0000000000', 'Chennai'),
('Customer 5', '0000000000', 'Hyderabad');

INSERT INTO restaurants (restaurant_name, city) VALUES
('Pizza Hut', 'Hyderabad'),
('Dominos', 'Vijayawada'),
('Burger King', 'Bengaluru'),
('Paradise Biryani', 'Hyderabad'),
('KFC', 'Chennai');

INSERT INTO menu_items (restaurant_id, item_name, price) VALUES
(1, 'Veg Pizza', 249.00),
(1, 'Cheese Pizza', 299.00),
(2, 'Farmhouse Pizza', 349.00),
(2, 'Garlic Bread', 129.00),
(3, 'Whopper Burger', 199.00),
(3, 'French Fries', 99.00),
(4, 'Chicken Biryani', 299.00),
(4, 'Mutton Biryani', 399.00),
(5, 'Zinger Burger', 189.00),
(5, 'Hot Wings', 229.00);

INSERT INTO orders
(customer_id, restaurant_id, order_date, status, total_amount)
VALUES
(1, 1, '2024-01-10', 'Delivered', 548.00),
(2, 2, '2024-01-12', 'Delivered', 478.00),
(3, 3, '2024-01-15', 'Pending', 298.00),
(4, 4, '2024-01-18', 'Delivered', 698.00),
(5, 5, '2024-01-20', 'Cancelled', 189.00);

INSERT INTO order_items (order_id, item_id, quantity) VALUES
(1, 1, 1),
(1, 2, 1),
(2, 3, 1),
(2, 4, 1),
(3, 5, 1),
(3, 6, 1),
(4, 7, 1),
(4, 8, 1),
(5, 9, 1);

INSERT INTO payments
(order_id, payment_method, payment_status, amount)
VALUES
(1, 'UPI', 'Paid', 548.00),
(2, 'Credit Card', 'Paid', 478.00),
(3, 'Cash on Delivery', 'Pending', 298.00),
(4, 'Debit Card', 'Paid', 698.00),
(5, 'UPI', 'Refunded', 189.00);

Select * from payments;
Select * from order_items;
Select * from orders;
Select * from menu_items;
Select * from restaurants;
Select * from customers;

show databases;

INSERT INTO customers(customer_name,phone,city)VALUES ('Customer 6','0000000000','patai'),('Customer 7','0000000000','patai');
SELECT *
FROM customers
WHERE city IN ('patai', 'pune', 'earth515');

SELECT *
FROM customers
WHERE city NOT IN ('patai', 'pune', 'earth515');

SELECT *
FROM menu_items
WHERE price BETWEEN 100 AND 500;

SELECT *
FROM menu_items
WHERE item_name LIKE '%65%';

SELECT *
FROM menu_items
WHERE item_name LIKE '_e%';

UPDATE customers
SET phone = '100'
WHERE customer_id = 20;

DELETE FROM order_items
WHERE item_id = 1;

DELETE FROM menu_items
WHERE item_id = 1;

SELECT * FROM menu_items

truncate table customers;

drop table customers;

SELECT
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id;

SELECT
    c.customer_id,
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
RIGHT JOIN orders o
ON c.customer_id = o.customer_id;

SELECT
    c.customer_id,
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id

UNION ALL

SELECT
    c.customer_id,
    c.customer_name,
    o.order_id,
    o.total_amount
FROM customers c
RIGHT JOIN orders o
ON c.customer_id = o.customer_id;

SELECT
    r.restaurant_name,
    SUM(o.total_amount) AS total_revenue
FROM restaurants r
INNER JOIN orders o
ON r.restaurant_id = o.restaurant_id
GROUP BY r.restaurant_id, r.restaurant_name;

SELECT
    customer_id,
    COUNT(*) AS total_orders
FROM orders
GROUP BY customer_id
HAVING COUNT(*) > 50;

-- Task: Display restaurant name and total revenue instead of restaurant ID
SELECT
    r.restaurant_name,
    SUM(o.total_amount) AS total_revenue
FROM orders o
INNER JOIN restaurants r
ON o.restaurant_id = r.restaurant_id
GROUP BY r.restaurant_name;

CREATE VIEW order_summary AS
SELECT
    c.customer_name,
    o.order_id,
    o.order_date,
    r.restaurant_name,
    o.total_amount
FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id
INNER JOIN restaurants r
ON o.restaurant_id = r.restaurant_id;

SELECT * FROM order_summary;

-- To see only particular columns:
SELECT customer_name, restaurant_name, total_amount
FROM order_summary;

-- Create Index
CREATE INDEX idx_order_status
ON orders(order_date, status);

-- To check the indexes:
SHOW INDEX FROM orders;