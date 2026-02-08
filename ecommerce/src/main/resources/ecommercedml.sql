INSERT INTO ecommerce.roles (id, name) VALUES
                                 (1, 'ROLE_SYSTEM')
                                (2, 'ROLE_ADMIN'),
                                 (3, 'ROLE_CUSTOMER'),
                                 (4, 'ROLE_SELLER');
INSERT INTO ecommerce.users (id, name, email, password_hash, status)
VALUES
    (1, 'System Admin', 'admin@ecommerce.com',
     '$2a$10$7qF1yQkR0hE4zYcYw9F9zOZ9cJY9nZ2v9lQ5gM1Q0QyF0Ew9r5M1S',
     'ACTIVE');

INSERT INTO ecommerce.user_roles (user_id, role_id)
VALUES (1, 2);

INSERT INTO categories (id, name) VALUES
                                      (1, 'Electronics'),
                                      (2, 'Fashion'),
                                      (3, 'Home & Kitchen'),
                                      (4, 'Books'),
                                      (5, 'Sports');

INSERT INTO products (id, name, description, price, status, created_at) VALUES
                                                                            (101, 'iPhone 15', 'Apple smartphone', 79999.00, 'ACTIVE', NOW()),
                                                                            (102, 'Samsung Galaxy S24', 'Samsung flagship phone', 74999.00, 'ACTIVE', NOW()),
                                                                            (103, 'Nike Running Shoes', 'Comfortable running shoes', 5999.00, 'ACTIVE', NOW()),
                                                                            (104, 'Prestige Pressure Cooker', '5L cooker', 2499.00, 'ACTIVE', NOW()),
                                                                            (105, 'Clean Code', 'Programming book by Robert C Martin', 699.00, 'ACTIVE', NOW());

INSERT INTO product_category_mapping (product_id, category_id) VALUES
                                                                   (101, 1),
                                                                   (102, 1),
                                                                   (103, 2),
                                                                   (104, 3),
                                                                   (105, 4);

INSERT INTO inventory (product_id, available_qty, reserved_qty) VALUES
                                                                    (101, 100, 0),
                                                                    (102, 120, 0),
                                                                    (103, 200, 0),
                                                                    (104, 150, 0),
                                                                    (105, 300, 0);

INSERT INTO payment_methods (id, code, description) VALUES
                                                        (1, 'CARD', 'Credit/Debit Card'),
                                                        (2, 'UPI', 'Unified Payment Interface'),
                                                        (3, 'NET_BANKING', 'Internet Banking'),
                                                        (4, 'COD', 'Cash On Delivery');

INSERT INTO shipment_status_master (status_code, description) VALUES
                                                                  ('CREATED', 'Shipment created'),
                                                                  ('PICKED', 'Picked from warehouse'),
                                                                  ('IN_TRANSIT', 'In transit'),
                                                                  ('DELIVERED', 'Delivered successfully'),
                                                                  ('CANCELLED', 'Shipment cancelled');

INSERT INTO order_status_master (status_code, description) VALUES
                                                               ('CREATED', 'Order created'),
                                                               ('INVENTORY_RESERVED', 'Stock reserved'),
                                                               ('PAYMENT_SUCCESS', 'Payment successful'),
                                                               ('PAYMENT_FAILED', 'Payment failed'),
                                                               ('SHIPPED', 'Order shipped'),
                                                               ('COMPLETED', 'Order completed'),
                                                               ('CANCELLED', 'Order cancelled');

INSERT INTO kafka_topics (topic_name, description) VALUES
                                                       ('order-created', 'Order creation events'),
                                                       ('inventory-reserved', 'Inventory reservation events'),
                                                       ('payment-processed', 'Payment result events'),
                                                       ('shipment-created', 'Shipping events'),
                                                       ('order-completed', 'Order completion events');