package co.com.pragma.crediya.r2dbc.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("Loan_type")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class LoanTypeEntity {
    @Id
    @Column("id_loan_type")
    private Long idLoanType;
    private String name;
    @Column("minimum_amount")
    private Double minimumAmount;
    @Column("maximum_amount")
    private Double maximumAmount;
    @Column("interest_rate")
    private Double interestRate;
    @Column("automatic_validation")
    private boolean automaticValidation;
}
