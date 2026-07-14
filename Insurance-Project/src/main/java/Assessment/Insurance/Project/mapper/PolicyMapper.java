package Assessment.Insurance.Project.mapper;

import Assessment.Insurance.Project.dto.PolicyDto;
import Assessment.Insurance.Project.entity.Policy;

public class PolicyMapper {

    public static PolicyDto toDto(Policy policy) {

        if (policy == null) {
            return null;
        }

        PolicyDto policyDto = new PolicyDto();

        policyDto.setPolicyNumber(policy.getPolicyNumber());
        policyDto.setPolicyName(policy.getPolicyName());
        policyDto.setPolicyType(policy.getPolicyType());
        policyDto.setAmount(policy.getAmount());
        policyDto.setCoverageTerm(policy.getCoverageTerm());
        policyDto.setStartDate(policy.getStartDate());
        policyDto.setAssociatedCustomerId(policy.getAssociatedCustomerId());

        return policyDto;
    }

    public static Policy toEntity(PolicyDto policyDto) {

        if (policyDto == null) {
            return null;
        }

        Policy policy = new Policy();

        policy.setPolicyNumber(policyDto.getPolicyNumber());
        policy.setPolicyName(policyDto.getPolicyName());
        policy.setPolicyType(policyDto.getPolicyType());
        policy.setAmount(policyDto.getAmount());
        policy.setCoverageTerm(policyDto.getCoverageTerm());
        policy.setStartDate(policyDto.getStartDate());
        policy.setAssociatedCustomerId(policyDto.getAssociatedCustomerId());

        return policy;
    }
}