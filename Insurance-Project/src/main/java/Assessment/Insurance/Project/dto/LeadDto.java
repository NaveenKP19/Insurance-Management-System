package Assessment.Insurance.Project.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeadDto {

    private Long leadId;

    @NotBlank(message = "Prospect name is required")
    private String prospectName;

    @NotBlank(message = "Contact information is required")
    private String contactInfo;

    @NotBlank(message = "Referral source is required")
    private String referralSource;

    @NotBlank(message = "Lead status is required")
    private String leadStatus;

    @NotBlank(message = "Assigned agent name is required")
    private String assignedAgentName;

}