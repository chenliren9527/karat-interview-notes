CREATE TABLE payment (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id       VARCHAR(64)  NOT NULL,
    order_id        VARCHAR(64)  NOT NULL,
    idempotency_key VARCHAR(128) NOT NULL,
    amount          DECIMAL(19, 2) NOT NULL,
    status          VARCHAR(16)  NOT NULL,
    created_at      TIMESTAMP    NOT NULL
);

-- 关键：由数据库保证「一个租户下，一个幂等键只能有一条记录」。
CREATE UNIQUE INDEX uk_payment_idem ON payment (tenant_id, idempotency_key);
