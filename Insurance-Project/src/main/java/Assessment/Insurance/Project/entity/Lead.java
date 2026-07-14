package Assessment.Insurance.Project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "leads")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long leadId;

    @NotBlank(message = "Prospect name is required")
    @Column(nullable = false)
    private String prospectName;

    @NotBlank(message = "Contact information is required")
    @Column(nullable = false)
    private String contactInfo;

    @NotBlank(message = "Referral source is required")
    @Column(nullable = false)
    private String referralSource;

    @NotBlank(message = "Lead status is required")
    @Column(nullable = false)
    private String leadStatus;

    @NotBlank(message = "Assigned agent name is required")
    @Column(nullable = false)
    private String assignedAgentName;

}