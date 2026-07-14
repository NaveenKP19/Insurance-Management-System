package Assessment.Insurance.Project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import Assessment.Insurance.Project.dto.PolicyDto;
import Assessment.Insurance.Project.service.PolicyService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/policies")
@CrossOrigin(origins = "http://127.0.0.1:5500")
@Validated
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    @PostMapping
    public ResponseEntity<PolicyDto> addPolicy(@Valid @RequestBody PolicyDto policyDto) {

        PolicyDto savedPolicy = policyService.addPolicy(policyDto);

        return new ResponseEntity<>(savedPolicy, HttpStatus.CREATED);
    }

    @GetMapping("/{policyNumber}")
    public ResponseEntity<PolicyDto> getPolicyById(@PathVariable Long policyNumber) {

        PolicyDto policy = policyService.getPolicyById(policyNumber);

        return ResponseEntity.ok(policy);
    }

    @GetMapping
    public ResponseEntity<List<PolicyDto>> getAllPolicies() {

        List<PolicyDto> policies = policyService.getAllPolicies();

        return ResponseEntity.ok(policies);
    }

    @PutMapping("/{policyNumber}")
    public ResponseEntity<PolicyDto> updatePolicy(
            @PathVariable Long policyNumber,
            @Valid @RequestBody PolicyDto policyDto) {

        PolicyDto updatedPolicy = policyService.updatePolicy(policyNumber, policyDto);

        return ResponseEntity.ok(updatedPolicy);
    }

    @DeleteMapping("/{policyNumber}")
    public ResponseEntity<String> deletePolicy(@PathVariable Long policyNumber) {

        policyService.deletePolicy(policyNumber);

        return ResponseEntity.ok("Policy deleted successfully.");
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<PolicyDto>> getPoliciesByCustomerId(@PathVariable Long customerId) {

        List<PolicyDto> policies = policyService.getPoliciesByCustomerId(customerId);

        return ResponseEntity.ok(policies);
    }
}