CREATE TABLE payment (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id       VARCHAR(64)  NOT NULL,
    order_id        VARCHAR(64)  NOT NULL,
    idempotency_key VARCHAR(128) NOT NULL,
    amount          DECIMAL(19, 2) NOT NULL,
    status          VARCHAR(16)  NOT NULL,
    created_at      TIMESTAMP    NOT NULL
);

-- 故意没有唯一索引：这是 bug 的一半。
-- 另一半在 PaymentService：它直接 save，没有先查、也没有处理并发冲突。
