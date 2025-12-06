-- init.sql
-- Скрипт для создания схемы БД для Hibernate pet-проекта

-- Установка кодировки и collation (PostgreSQL)
SET client_encoding = 'UTF8';

-- Таблица пользователей
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    version INTEGER NOT NULL DEFAULT 1
);

-- Таблица товаров
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock_quantity INTEGER NOT NULL DEFAULT 0,
    category VARCHAR(100),
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    version INTEGER NOT NULL DEFAULT 1
);

-- Таблица заказов
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    total_amount DECIMAL(10,2) NOT NULL DEFAULT 0,
    version INTEGER NOT NULL DEFAULT 1
);

-- Таблица позиций заказа
CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    product_id BIGINT NOT NULL REFERENCES products(id),
    quantity INTEGER NOT NULL,
    price_at_purchase DECIMAL(10,2) NOT NULL,
    UNIQUE(order_id, product_id)
);

-- Таблица платежей
CREATE TABLE payments (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT UNIQUE NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    provider VARCHAR(100),
    external_id VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Таблица движений склада
CREATE TABLE inventory_movements (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES products(id),
    delta INTEGER NOT NULL,  -- Может быть отрицательным для списания
    reason VARCHAR(255) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_orders_user_id ON orders(user_id);
CREATE INDEX idx_orders_status ON orders(status, created_at);
CREATE INDEX idx_orders_created_at ON orders(created_at);

CREATE INDEX idx_order_items_order_id ON order_items(order_id);
CREATE INDEX idx_order_items_product_id ON order_items(product_id);

CREATE INDEX idx_payments_order_id ON payments(order_id);
CREATE INDEX idx_payments_status ON payments(status);

CREATE INDEX idx_inventory_movements_product_id ON inventory_movements(product_id);
CREATE INDEX idx_inventory_movements_created_at ON inventory_movements(created_at, product_id);

-- Композитный индекс для типичных поисковых запросов по заказам
CREATE INDEX idx_orders_user_status_date ON orders(user_id, status, created_at);

-- Индекс для оптимистичной блокировки (version)
CREATE INDEX idx_products_version ON products(version);
CREATE INDEX idx_orders_version ON orders(version);

-- Тестовые данные для демонстрации
INSERT INTO users (email, name, status) VALUES
('user1@example.com', 'Иван Иванов', 'ACTIVE'),
('user2@example.com', 'Петр Петров', 'ACTIVE'),
('user3@example.com', 'Сидор Сидоров', 'BLOCKED');

INSERT INTO products (name, description, price, stock_quantity, category) VALUES
('iPhone 15', 'Смартфон Apple', 89999.00, 10, 'smartphones'),
('MacBook Air', 'Ноутбук Apple', 129999.00, 5, 'laptops'),
('AirPods Pro', 'Беспроводные наушники', 24999.00, 20, 'headphones'),
('Samsung Galaxy S24', 'Смартфон Samsung', 79999.00, 15, 'smartphones');

-- Комментарии для документации
COMMENT ON TABLE users IS 'Пользователи системы';
COMMENT ON TABLE products IS 'Каталог товаров с остатками';
COMMENT ON TABLE orders IS 'Заказы пользователей';
COMMENT ON COLUMN orders.version IS 'Для optimistic locking в Hibernate';
COMMENT ON TABLE order_items IS 'Позиции заказов (с ценой на момент покупки)';
COMMENT ON TABLE payments IS 'Платежи по заказам (1:1)';
COMMENT ON TABLE inventory_movements IS 'История движений товаров на складе';
