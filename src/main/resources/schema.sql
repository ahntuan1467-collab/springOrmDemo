DROP TABLE IF EXISTS customers;

CREATE TABLE customers (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           name VARCHAR(100) NOT NULL,
                           age INT,
                           email VARCHAR(100),
                           phone_number VARCHAR(20)
);
