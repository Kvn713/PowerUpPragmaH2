package co.com.pragma.crediya.model.application;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Application {
    private UUID idApplication;
    private String document;
    private Double amount;
    private Integer term;
    private String email;
    private String loanType;
    private Long idStatus;
    private Long idLoanType;
}
