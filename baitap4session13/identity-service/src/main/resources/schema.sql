CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(60) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER'
);

CREATE TABLE IF NOT EXISTS demo_products (
    id BIGINT PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    price NUMERIC(12, 2) NOT NULL CHECK (price >= 0)
);

INSERT INTO demo_products (id, name, price) VALUES
    (1, 'Chuột không dây', 250000),
    (2, 'Bàn phím cơ', 650000)
ON CONFLICT (id) DO NOTHING;
