-- ===========================================
-- Base de données pour le catalogue
-- ===========================================
CREATE DATABASE IF NOT EXISTS catalog_db;

USE catalog_db;

-- Table des produits
CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(500),
    price DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL
);

-- ===========================================
-- Base de données pour les commandes
-- ===========================================
CREATE DATABASE IF NOT EXISTS order_db;

USE orders_db;

-- Table des commandes
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT NOT NULL,
    product_name VARCHAR(255) NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    order_date DATETIME NOT NULL
);