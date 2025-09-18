package co.com.pragma.crediya.usecase.returnapplitacionslist;

import co.com.pragma.crediya.model.application.gateways.ApplicationRepository;
import co.com.pragma.crediya.model.applicationlist.ApplicationList;
import co.com.pragma.crediya.model.loantype.LoanType;
import co.com.pragma.crediya.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.crediya.model.userconsumer.UserConsumer;
import co.com.pragma.crediya.model.userconsumer.gateways.UserConsumerRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class ReturnApplicationListUseCase {
    private final ApplicationRepository applicationRepository;
    private final LoanTypeRepository loanTypeRepository;
    private final UserConsumerRepository userConsumerRepository;

    public Flux<ApplicationList> applicationList(int pageCount, int size, Long idLoanType, Long idStatus, String token) {
        int mathPage = Math.max(pageCount, 0);
        int mathSize = Math.max(size, 1);
        int offset = mathPage * mathSize;

        return applicationRepository.filterApplication(offset, mathSize, idLoanType, idStatus)
                .flatMap(application -> {
                            return Mono.zip(
                                            loanTypeRepository.getById(application.getIdLoanType()),
                                            userConsumerRepository.getClientByDocument(application.getDocument(), token)
                                    )
                                    .map(tuple -> {
                                        LoanType loanType = tuple.getT1();
                                        UserConsumer user = tuple.getT2();

                                        String statusName = statusConvert(application.getIdStatus());
                                        Double monthlyAmountResult = 0.0;
                                        if (application.getIdStatus() != null && application.getIdStatus() == 4) {
                                            monthlyAmountResult = monthlyPayment(
                                                    application.getAmount(),
                                                    loanType.getInterestRate(),
                                                    application.getTerm());
                                        }
                                        return new ApplicationList(
                                                application.getIdApplication(),
                                                application.getAmount(),
                                                application.getTerm(),
                                                application.getEmail(),
                                                user.getName(),
                                                loanType.getName(),
                                                loanType.getInterestRate(),
                                                statusName,
                                                user.getSalary(),
                                                monthlyAmountResult
                                        );
                                    });
                        }
                )
                .onErrorResume(e -> Mono.error(new IllegalArgumentException("Failed Consult: " + e)));
    }

    private static String statusConvert(Long idStatus) {
        if (idStatus == null) return "Unknown";
        return switch (idStatus.intValue()) {
            case 1 -> "Pending review";
            case 2 -> "Rejected";
            case 3 -> "Manual Review";
            case 4 -> "Approved";
            default -> "Unknown";
        };
    }

    private static Double monthlyPayment(Double amount, Double interestRate, Integer term) {
        if (amount == null || amount <= 0.0) {
            return 0.0;
        }
        if (interestRate == null) interestRate = 0.0;
        if (term == null || term <= 0) {
            return 0.0;
        }

        if (interestRate == 0.0) {
            return amount / term;
        }

        double monthly = (interestRate / 100) / 12;
        return amount * (monthly * Math.pow(1 + monthly, term)) / (Math.pow(1 + monthly, term) - 1);
    }


}
