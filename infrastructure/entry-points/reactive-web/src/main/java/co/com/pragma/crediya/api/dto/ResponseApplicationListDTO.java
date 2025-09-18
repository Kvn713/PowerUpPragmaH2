package co.com.pragma.crediya.api.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ResponseApplicationListDTO(
        UUID id,
        Double amount,
        Integer term,
        String email,
        String name,
        String loanType,
        Double interestRate,
        String status,
        BigDecimal salary,
        Double monthlyAmount
) {
}
