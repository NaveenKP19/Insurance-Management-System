package Assessment.Insurance.Project.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "policies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Policy {

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long policyNumber;

    @NotBlank(message = "Policy name is required")
    @Column(nullable = false)
    private String policyName;

    @NotBlank(message = "Policy type is required")
    @Column(nullable = false)
    private String policyType;

    @NotNull(message = "Amount is required")
    @Min(value = 1, message = "Amount must be greater than 0")
    @Column(nullable = false)
    private Long amount;

    @NotBlank(message = "Coverage term is required")
    @Column(nullable = false)
    private String coverageTerm;

    @NotNull(message = "Start date is required")
    @Column(nullable = false)
    private LocalDate startDate;

    @NotNull(message = "Customer ID is required")
    @Column(nullable = false)
    private Long associatedCustomerId;

}