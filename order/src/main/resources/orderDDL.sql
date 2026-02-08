create database order_db;
use order_db;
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
