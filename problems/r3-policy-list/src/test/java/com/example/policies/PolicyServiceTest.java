package com.example.policies;

import com.example.policies.domain.Customer;
import com.example.policies.domain.Policy;
import com.example.policies.repo.CustomerRepository;
import com.example.policies.repo.PolicyRepository;
import com.example.policies.service.PolicyService;
import jakarta.persistence.EntityManagerFactory;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestPropertySource(properties = "spring.jpa.properties.hibernate.generate_statistics=true")
class PolicyServiceTest {

    @Autowired
    PolicyService service;

    @Autowired
    PolicyRepository policyRepo;

    @Autowired
    CustomerRepository customerRepo;

    @Autowired
    EntityManagerFactory emf;

    private Statistics stats;

    @BeforeEach
    void seed() {
        policyRepo.deleteAll();
        customerRepo.deleteAll();
        Customer alice = customerRepo.save(new Customer("Alice"));
        Customer bob = customerRepo.save(new Customer("Bob"));
        policyRepo.save(new Policy("t1", alice.getId(), "ACTIVE"));
        policyRepo.save(new Policy("t1", bob.getId(), "ACTIVE"));
        policyRepo.save(new Policy("t1", alice.getId(), "ACTIVE"));

        stats = emf.unwrap(SessionFactory.class).getStatistics();
        stats.clear();
    }

    @Test
    void returnsPoliciesWithCustomerNames() {
        assertThat(service.getPolicies("t1"))
                .extracting("customerName")
                .containsExactlyInAnyOrder("Alice", "Bob", "Alice");
    }

    @Test
    void loadsTheTenantAndItsCustomersInTwoQueries() {
        service.getPolicies("t1");

        assertThat(stats.getPrepareStatementCount()).isLessThanOrEqualTo(2);
    }
}
