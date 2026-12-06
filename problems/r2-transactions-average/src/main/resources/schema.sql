CREATE TABLE txn (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id VARCHAR(64)    NOT NULL,
    amount      DECIMAL(19, 2) NOT NULL,
    status      VARCHAR(16)    NOT NULL,
    created_at  TIMESTAMP      NOT NULL
);

CREATE INDEX ix_txn_customer ON txn (customer_id);
