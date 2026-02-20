CREATE DATABASE IF NOT EXISTS components_database;

USE components_database;

CREATE TABLE components (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    type VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    weight DECIMAL(10, 2) NOT NULL,
    inStock BOOLEAN NOT NULL
);

SELECT * from components