-- schema.sql
DROP TABLE IF EXISTS trade_audit_log;
DROP TABLE IF EXISTS security_master;
DROP TABLE IF EXISTS customer_master;

CREATE TABLE security_master (
    symbol VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(30) NOT NULL,
    tick_size DECIMAL(10, 6) NOT NULL,
    lot_size INT NOT NULL
);

CREATE TABLE customer_master (
    customer_id VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    account_type VARCHAR(30) NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE trade_audit_log (
    trade_id VARCHAR(64) PRIMARY KEY,
    symbol VARCHAR(20) NOT NULL,
    price DECIMAL(18, 6) NOT NULL,
    qty INT NOT NULL,
    source VARCHAR(30) NOT NULL,
    event_time TIMESTAMP(3) NOT NULL,
    created_at TIMESTAMP(3) DEFAULT CURRENT_TIMESTAMP(3)
);
