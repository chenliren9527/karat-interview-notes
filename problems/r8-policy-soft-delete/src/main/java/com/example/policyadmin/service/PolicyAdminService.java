package com.example.policyadmin.service;

import com.example.policyadmin.domain.Policy;
import com.example.policyadmin.repo.AuditEntryRepository;
import com.example.policyadmin.repo.PolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PolicyAdminService {

    private final PolicyRepository policyRepo;
    private final AuditEntryRepository auditRepo;

    public PolicyAdminService(PolicyRepository policyRepo, AuditEntryRepository auditRepo) {
        this.policyRepo = policyRepo;
        this.auditRepo = auditRepo;
    }

    @Transactional
    public void deletePolicy(Long id, String actor) {
        policyRepo.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Policy> list(String tenantId) {
        return policyRepo.findByTenantId(tenantId);
    }
}
