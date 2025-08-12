package com.policy360.policy.service;

import com.policy360.policy.entity.Policy;

import java.util.List;

public interface PolicyService {

    Policy createPolicy(Policy policy);

    Policy getPolicyById(Long id);

    List<Policy> getAllPolicies(int page, int size);

    Policy updatePolicy(Long id, Policy policy);

    void deletePolicy(Long id);

    List<Policy> getPoliciesByCustomerId(Long customerId);
}
