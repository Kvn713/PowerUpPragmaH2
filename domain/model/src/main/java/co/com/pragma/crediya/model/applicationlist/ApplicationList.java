package co.com.pragma.crediya.model.applicationlist;

import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
//import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class ApplicationList {
    private UUID id;
    private Double amount;
    private Integer term;
    private String email;
    private String name;
    private String loanType;
    private Double interestRate;
    private String status;
    private BigDecimal salary;
    private Double monthlyAmount;
}
