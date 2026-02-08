create database ecommerce;
use ecommerce;
CREATE TABLE users (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(150) NOT NULL UNIQUE,
                       password_hash VARCHAR(255) NOT NULL,
                       status VARCHAR(20) DEFAULT 'ACTIVE',
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE roles (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       name VARCHAR(50) UNIQUE
);

CREATE TABLE user_roles (
                            user_id BIGINT,
                            role_id BIGINT,
                            PRIMARY KEY (user_id, role_id)
);

CREATE TABLE products (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT,
                          name VARCHAR(200),
                          description TEXT,
                          price DECIMAL(10,2),
                          status VARCHAR(20),
                          created_at TIMESTAMP
);

CREATE TABLE categories (
                            id BIGINT PRIMARY KEY AUTO_INCREMENT,
                            name VARCHAR(100)
);

CREATE TABLE product_category_mapping (
                                          product_id BIGINT,
                                          category_id BIGINT,
                                          PRIMARY KEY (product_id, category_id)
);

CREATE TABLE inventory (
                           product_id BIGINT PRIMARY KEY,
                           available_qty INT NOT NULL,
                           reserved_qty INT NOT NULL
);

CREATE TABLE orders (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                        user_id BIGINT,
                        status VARCHAR(30),
                        total_amount DECIMAL(10,2),
                        created_at TIMESTAMP
);

CREATE TABLE order_items (
                             id BIGINT PRIMARY KEY AUTO_INCREMENT,
                             order_id BIGINT,
                             product_id BIGINT,
                             quantity INT,
                             price DECIMAL(10,2)
);

CREATE TABLE order_view (
                            order_id BIGINT PRIMARY KEY,
                            user_email VARCHAR(150),
                            total_amount DECIMAL(10,2),
                            status VARCHAR(30),
                            created_at TIMESTAMP
);

CREATE TABLE payments (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT,
                          order_id BIGINT,
                          amount DECIMAL(10,2),
                          status VARCHAR(30),
                          transaction_ref VARCHAR(100),
                          created_at TIMESTAMP
);

CREATE TABLE shipments (
                           id BIGINT PRIMARY KEY AUTO_INCREMENT,
                           order_id BIGINT,
                           address TEXT,
                           status VARCHAR(30),
                           tracking_id VARCHAR(100),
                           created_at TIMESTAMP
);

CREATE TABLE saga_state (
                            saga_id VARCHAR(100) PRIMARY KEY,
                            order_id BIGINT,
                            current_step VARCHAR(50),
                            status VARCHAR(30),
                            updated_at TIMESTAMP
);

CREATE TABLE event_store (
                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                             aggregate_id VARCHAR(100),
                             event_type VARCHAR(100),
                             payload JSON,
                             created_at TIMESTAMP
);

CREATE TABLE payment_methods (
                                 id BIGINT PRIMARY KEY,
                                 code VARCHAR(50),
                                 description VARCHAR(100)
);

CREATE TABLE shipment_status_master (
                                        status_code VARCHAR(30) PRIMARY KEY,
                                        description VARCHAR(100)
);

CREATE TABLE order_status_master (
                                     status_code VARCHAR(30) PRIMARY KEY,
                                     description VARCHAR(100)
);

CREATE TABLE kafka_topics (
                              topic_name VARCHAR(100) PRIMARY KEY,
                              description VARCHAR(200)
);

