CREATE TABLE policy (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    tenant_id  VARCHAR(64) NOT NULL,
    status     VARCHAR(16) NOT NULL,
    deleted_at TIMESTAMP   NULL
);

CREATE TABLE audit_log (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    policy_id   BIGINT      NOT NULL,
    action      VARCHAR(32) NOT NULL,
    actor       VARCHAR(64) NOT NULL,
    occurred_at TIMESTAMP   NOT NULL
);
