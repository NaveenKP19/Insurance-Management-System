package Assessment.Insurance.Project.service.serviceImple;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Assessment.Insurance.Project.dto.PolicyDto;
import Assessment.Insurance.Project.entity.Policy;
import Assessment.Insurance.Project.mapper.PolicyMapper;
import Assessment.Insurance.Project.repository.PolicyRepository;
import Assessment.Insurance.Project.service.PolicyService;

@Service
public class PolicyServiceImpl implements PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    @Override
    public PolicyDto addPolicy(PolicyDto policyDto) {

        Policy policy = PolicyMapper.toEntity(policyDto);

        Policy savedPolicy = policyRepository.save(policy);

        return PolicyMapper.toDto(savedPolicy);
    }

    @Override
    public PolicyDto getPolicyById(Long policyNumber) {

        Policy policy = policyRepository.findById(policyNumber).orElse(null);

        return PolicyMapper.toDto(policy);
    }

    @Override
    public List<PolicyDto> getAllPolicies() {

        return policyRepository.findAll()
                .stream()
                .map(PolicyMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PolicyDto updatePolicy(Long policyNumber, PolicyDto policyDto) {

        Policy policy = PolicyMapper.toEntity(policyDto);
        policy.setPolicyNumber(policyNumber);

        Policy updatedPolicy = policyRepository.save(policy);

        return PolicyMapper.toDto(updatedPolicy);
    }

    @Override
    public void deletePolicy(Long policyNumber) {

        policyRepository.deleteById(policyNumber);
    }

    @Override
    public List<PolicyDto> getPoliciesByCustomerId(Long customerId) {

        return policyRepository.findByAssociatedCustomerId(customerId)
                .stream()
                .map(PolicyMapper::toDto)
                .collect(Collectors.toList());
    }
}