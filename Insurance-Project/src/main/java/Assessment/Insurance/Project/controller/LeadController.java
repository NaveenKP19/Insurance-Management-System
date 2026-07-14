package Assessment.Insurance.Project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import Assessment.Insurance.Project.dto.LeadDto;
import Assessment.Insurance.Project.service.LeadService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/leads")
@CrossOrigin(origins = "http://127.0.0.1:5500")

@Validated
public class LeadController {

    @Autowired
    private LeadService leadService;

    @PostMapping
    public ResponseEntity<LeadDto> addLead(@Valid @RequestBody LeadDto leadDto) {

        LeadDto savedLead = leadService.addLead(leadDto);

        return new ResponseEntity<>(savedLead, HttpStatus.CREATED);
    }

    @GetMapping("/{leadId}")
    public ResponseEntity<LeadDto> getLeadById(@PathVariable Long leadId) {

        LeadDto lead = leadService.getLeadById(leadId);

        return ResponseEntity.ok(lead);
    }

    @GetMapping
    public ResponseEntity<List<LeadDto>> getAllLeads() {

        List<LeadDto> leads = leadService.getAllLeads();

        return ResponseEntity.ok(leads);
    }

    @PutMapping("/{leadId}")
    public ResponseEntity<LeadDto> updateLead(
            @PathVariable Long leadId,
            @Valid @RequestBody LeadDto leadDto) {

        LeadDto updatedLead = leadService.updateLead(leadId, leadDto);

        return ResponseEntity.ok(updatedLead);
    }

    @DeleteMapping("/{leadId}")
    public ResponseEntity<String> deleteLead(@PathVariable Long leadId) {

        leadService.deleteLead(leadId);

        return ResponseEntity.ok("Lead deleted successfully.");
    }

    @GetMapping("/status/{leadStatus}")
    public ResponseEntity<List<LeadDto>> getLeadsByStatus(@PathVariable String leadStatus) {

        List<LeadDto> leads = leadService.getLeadsByStatus(leadStatus);

        return ResponseEntity.ok(leads);
    }
}