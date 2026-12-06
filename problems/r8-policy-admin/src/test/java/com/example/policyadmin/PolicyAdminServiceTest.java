package com.example.policyadmin;

import com.example.policyadmin.domain.Policy;
import com.example.policyadmin.repo.AuditEntryRepository;
import com.example.policyadmin.repo.PolicyRepository;
import com.example.policyadmin.service.PolicyAdminService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PolicyAdminServiceTest {

    @Autowired
    PolicyAdminService service;

    @Autowired
    PolicyRepository policyRepo;

    @Autowired
    AuditEntryRepository auditRepo;

    private Long policyId;

    @BeforeEach
    void seed() {
        auditRepo.deleteAll();
        policyRepo.deleteAll();
        policyId = policyRepo.save(new Policy("t1", "ACTIVE")).getId();
    }

    @Test
    void listsPoliciesOfTheTenant() {
        assertThat(service.list("t1")).hasSize(1);
    }

    @Test
    void deleteKeepsTheRecordForAudit() {
        service.deletePolicy(policyId, "alice");

        assertThat(policyRepo.findById(policyId)).isPresent();
        Policy stored = policyRepo.findById(policyId).orElseThrow();
        assertThat(stored.getDeletedAt()).isNotNull();
        assertThat(auditRepo.count()).isEqualTo(1);

        var audit = auditRepo.findAll().get(0);
        assertThat(audit.getAction()).isEqualTo("DELETE");
        assertThat(audit.getActor()).isEqualTo("alice");
    }

    @Test
    void deletedPolicyDisappearsFromTheList() {
        service.deletePolicy(policyId, "alice");

        assertThat(service.list("t1")).isEmpty();
    }
}
