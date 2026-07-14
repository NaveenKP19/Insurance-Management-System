package Assessment.Insurance.Project.mapper;

import Assessment.Insurance.Project.dto.LeadDto;
import Assessment.Insurance.Project.entity.Lead;

public class LeadMapper {

    public static LeadDto toDto(Lead lead) {

        if (lead == null) {
            return null;
        }

        LeadDto dto = new LeadDto();

        dto.setLeadId(lead.getLeadId());
        dto.setProspectName(lead.getProspectName());
        dto.setContactInfo(lead.getContactInfo());
        dto.setReferralSource(lead.getReferralSource());
        dto.setLeadStatus(lead.getLeadStatus());
        dto.setAssignedAgentName(lead.getAssignedAgentName());

        return dto;
    }

    public static Lead toEntity(LeadDto dto) {

        if (dto == null) {
            return null;
        }

        Lead lead = new Lead();

        lead.setLeadId(dto.getLeadId());
        lead.setProspectName(dto.getProspectName());
        lead.setContactInfo(dto.getContactInfo());
        lead.setReferralSource(dto.getReferralSource());
        lead.setLeadStatus(dto.getLeadStatus());
        lead.setAssignedAgentName(dto.getAssignedAgentName());

        return lead;
    }
}