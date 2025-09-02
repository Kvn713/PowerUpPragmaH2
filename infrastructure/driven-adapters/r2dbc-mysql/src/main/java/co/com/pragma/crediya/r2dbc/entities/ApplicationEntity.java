package co.com.pragma.crediya.r2dbc.entities;

import lombok.*;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

@Table("Application")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ApplicationEntity {
    @Column("id_application")
    private UUID idApplication;
    private String document;
    private Double amount;
    private Integer term;
    private String email;
    private String loanType;
    @Column("id_status")
    private Long idStatus;
    @Column("id_loan_type")
    private Long idLoanType;
}
