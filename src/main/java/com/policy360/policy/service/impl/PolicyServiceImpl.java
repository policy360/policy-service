package com.policy360.policy.service.impl;

import com.policy360.policy.entity.Policy;
import com.policy360.policy.repository.PolicyRepository;
import com.policy360.policy.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public Policy createPolicy(Policy policy) {
        return policyRepository.save(policy);
    }

    @Override
    public Policy getPolicyById(Long id) {
        return policyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Policy not found with id: " + id));
    }

    @Override
    public List<Policy> getAllPolicies(int page, int size) {
        return policyRepository.findAll(PageRequest.of(page, size)).getContent();
    }

    @Override
    public Policy updatePolicy(Long id, Policy policy) {
        Policy existing = getPolicyById(id);
        existing.setPolicyNumber(policy.getPolicyNumber());
        existing.setPolicyType(policy.getPolicyType());
        existing.setPremiumAmount(policy.getPremiumAmount());
        existing.setStartDate(policy.getStartDate());
        existing.setEndDate(policy.getEndDate());
        existing.setStatus(policy.getStatus());
        existing.setCustomerId(policy.getCustomerId());
        return policyRepository.save(existing);
    }

    @Override
    public void deletePolicy(Long id) {
        policyRepository.deleteById(id);
    }

    @Override
    public List<Policy> getPoliciesByCustomerId(Long customerId) {
        return policyRepository.findByCustomerId(customerId);
    }
}
