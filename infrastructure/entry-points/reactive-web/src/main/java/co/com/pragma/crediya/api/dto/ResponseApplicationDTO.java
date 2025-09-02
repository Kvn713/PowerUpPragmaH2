package co.com.pragma.crediya.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ResponseApplicationDTO(
        UUID idApplication,
        String document,
        Double amount,
        Integer term,
        String email,
        String loanType,
        Long idStatus,
        Long idLoanType
) {
}