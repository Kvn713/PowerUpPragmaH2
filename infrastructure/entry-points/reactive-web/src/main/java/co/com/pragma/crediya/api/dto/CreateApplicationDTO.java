package co.com.pragma.crediya.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateApplicationDTO(
        UUID idApplication,

         @NotNull(message = "Bad Request - document is null")
         @NotEmpty(message = "Bad Request - document is Empty")
         String document,

         @NotNull(message = "Bad Request - amount is null")
         Double amount,

         @NotNull(message = "Bad Request - term is null")
         Integer term,

         @NotNull(message = "Bad Request - email is null")
         @NotEmpty(message = "Bad Request - email is empty")
         @Email(message = "Bad Request - email bad format",
                 regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
         String email,

         @NotNull(message = "Bad Request - loanType is null")
         @NotEmpty(message = "Bad Request - loanType is Empty")
         String loanType,
         Long idStatus,
         Long idLoanType
) {
}
