package Assessment.Insurance.Project.service;

import java.util.List;

import Assessment.Insurance.Project.dto.PolicyDto;

public interface PolicyService {

    PolicyDto addPolicy(PolicyDto policyDto);

    PolicyDto getPolicyById(Long policyNumber);

    List<PolicyDto> getAllPolicies();

    PolicyDto updatePolicy(Long policyNumber, PolicyDto policyDto);

    void deletePolicy(Long policyNumber);

    List<PolicyDto> getPoliciesByCustomerId(Long customerId);

}