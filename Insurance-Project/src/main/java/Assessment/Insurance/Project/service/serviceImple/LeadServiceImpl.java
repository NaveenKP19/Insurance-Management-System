package Assessment.Insurance.Project.service.serviceImple;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Assessment.Insurance.Project.dto.LeadDto;
import Assessment.Insurance.Project.entity.Lead;
import Assessment.Insurance.Project.mapper.LeadMapper;
import Assessment.Insurance.Project.repository.LeadRepository;
import Assessment.Insurance.Project.service.LeadService;

@Service
public class LeadServiceImpl implements LeadService {

    @Autowired
    private LeadRepository leadRepository;

    @Override
    public LeadDto addLead(LeadDto leadDto) {

        Lead lead = LeadMapper.toEntity(leadDto);

        Lead savedLead = leadRepository.save(lead);

        return LeadMapper.toDto(savedLead);
    }

    @Override
    public LeadDto getLeadById(Long leadId) {

        Lead lead = leadRepository.findById(leadId).orElse(null);

        return LeadMapper.toDto(lead);
    }

    @Override
    public List<LeadDto> getAllLeads() {

        return leadRepository.findAll()
                .stream()
                .map(LeadMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LeadDto updateLead(Long leadId, LeadDto leadDto) {

        Lead lead = LeadMapper.toEntity(leadDto);
        lead.setLeadId(leadId);

        Lead updatedLead = leadRepository.save(lead);

        return LeadMapper.toDto(updatedLead);
    }

    @Override
    public void deleteLead(Long leadId) {

        leadRepository.deleteById(leadId);
    }

    @Override
    public List<LeadDto> getLeadsByStatus(String leadStatus) {

        return leadRepository.findByLeadStatus(leadStatus)
                .stream()
                .map(LeadMapper::toDto)
                .collect(Collectors.toList());
    }
}