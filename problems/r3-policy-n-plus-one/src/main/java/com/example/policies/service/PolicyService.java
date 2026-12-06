package com.example.policies.service;

import com.example.policies.domain.Customer;
import com.example.policies.domain.Policy;
import com.example.policies.repo.CustomerRepository;
import com.example.policies.repo.PolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PolicyService {

    private final PolicyRepository policyRepo;
    private final CustomerRepository customerRepo;

    public PolicyService(PolicyRepository policyRepo, CustomerRepository customerRepo) {
        this.policyRepo = policyRepo;
        this.customerRepo = customerRepo;
    }

    @Transactional(readOnly = true)
    public List<PolicyView> getPolicies(String tenantId) {
        List<Policy> policies = policyRepo.findByTenantId(tenantId);
        return policies.stream()
                .map(p -> {
                    Customer customer = customerRepo.findById(p.getCustomerId())
                            .orElseThrow();
                    return new PolicyView(p.getId(), customer.getName(), p.getStatus());
                })
                .toList();
    }
}
