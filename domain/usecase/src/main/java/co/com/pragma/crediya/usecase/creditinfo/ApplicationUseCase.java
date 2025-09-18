package co.com.pragma.crediya.usecase.creditinfo;


import co.com.pragma.crediya.model.application.Application;
import co.com.pragma.crediya.model.application.gateways.ApplicationRepository;
import co.com.pragma.crediya.model.loantype.LoanType;
import co.com.pragma.crediya.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.crediya.model.userconsumer.gateways.UserConsumerRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;


@RequiredArgsConstructor
public class ApplicationUseCase {

    private final ApplicationRepository applicationRepository;
    private final LoanTypeRepository loanTypeRepository;
    private final UserConsumerRepository userConsumerRepository;

    public Mono<Application> newCredit(Application application, String token) {
        application.setIdApplication(UUID.randomUUID());
        application.setIdStatus(1L);

        return userConsumerRepository.getClientByDocument(application.getDocument(), token)
                .flatMap(user -> application.getEmail().equals(user.getEmail())
                        ? validateLoanType(application.getLoanType())
                        .flatMap(loan -> {
                            application.setIdLoanType(loan.getIdLoanType());
                            return applicationRepository.save(application)
                                    .onErrorResume(error -> Mono.error(new Throwable("User Not Found -> " + error)));
                        }) : Mono.error(new IllegalArgumentException("Email not is equals")));
    }

    private Mono<LoanType> validateLoanType(String loanType) {
        return loanTypeRepository.getName(loanType)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Loan Type Not Found")));
    }

}
