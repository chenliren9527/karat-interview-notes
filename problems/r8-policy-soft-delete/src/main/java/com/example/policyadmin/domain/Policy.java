package com.example.policyadmin.domain;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "policy")
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(nullable = false)
    private String status;

    @Column(name = "deleted_at")
    private Instant deletedAt;

    protected Policy() {
    }

    public Policy(String tenantId, String status) {
        this.tenantId = tenantId;
        this.status = status;
    }

    public Long getId() { return id; }
    public String getTenantId() { return tenantId; }
    public String getStatus() { return status; }
    public Instant getDeletedAt() { return deletedAt; }
}
