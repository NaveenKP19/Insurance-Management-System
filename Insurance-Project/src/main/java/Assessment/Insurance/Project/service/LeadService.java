package Assessment.Insurance.Project.service;

import java.util.List;

import Assessment.Insurance.Project.dto.LeadDto;

public interface LeadService {

    LeadDto addLead(LeadDto leadDto);

    LeadDto getLeadById(Long leadId);

    List<LeadDto> getAllLeads();

    LeadDto updateLead(Long leadId, LeadDto leadDto);

    void deleteLead(Long leadId);

    List<LeadDto> getLeadsByStatus(String leadStatus);

}