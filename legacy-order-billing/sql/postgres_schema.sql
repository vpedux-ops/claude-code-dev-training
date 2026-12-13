-- PostgreSQL 16 Target Schema for Legacy Order & Billing Training
CREATE TABLE IF NOT EXISTS customers (
    customer_id   BIGSERIAL PRIMARY KEY,
    full_name     VARCHAR(120) NOT NULL,
    email         VARCHAR(160),
    tier          VARCHAR(20) NOT NULL DEFAULT 'STANDARD',
    region        VARCHAR(20) NOT NULL DEFAULT 'US-EAST',
    created_at    TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS orders (
    order_id         BIGSERIAL PRIMARY KEY,
    customer_id      BIGINT NOT NULL REFERENCES customers(customer_id),
    subtotal_amount  NUMERIC(12, 2) NOT NULL,
    discount_amount  NUMERIC(12, 2) NOT NULL DEFAULT 0.00,
    tax_amount       NUMERIC(12, 2) NOT NULL DEFAULT 0.00,
    total_amount     NUMERIC(12, 2) NOT NULL,
    status           VARCHAR(30) NOT NULL DEFAULT 'CREATED',
    created_at       TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS order_items (
    item_id      BIGSERIAL PRIMARY KEY,
    order_id     BIGINT NOT NULL REFERENCES orders(order_id),
    sku          VARCHAR(40) NOT NULL,
    quantity     INT NOT NULL,
    unit_price   NUMERIC(12, 2) NOT NULL
);

CREATE TABLE IF NOT EXISTS invoices (
    invoice_id     BIGSERIAL PRIMARY KEY,
    order_id       BIGINT NOT NULL REFERENCES orders(order_id),
    invoice_number VARCHAR(50) NOT NULL UNIQUE,
    amount_due     NUMERIC(12, 2) NOT NULL,
    payment_status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    issued_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS audit_events (
    event_id     BIGSERIAL PRIMARY KEY,
    entity_type  VARCHAR(40) NOT NULL,
    entity_id    BIGINT NOT NULL,
    action       VARCHAR(60) NOT NULL,
    created_at   TIMESTAMP NOT NULL DEFAULT NOW()
);

INSERT INTO customers (full_name, email, tier, region) VALUES
('Aarav Sharma', 'aarav@acme-corp.example', 'VIP', 'US-EAST'),
('Priya Nair', 'priya@globex.example', 'GOLD', 'EU-WEST'),
('Legacy Guest Account', NULL, 'STANDARD', 'US-EAST')
ON CONFLICT DO NOTHING;
