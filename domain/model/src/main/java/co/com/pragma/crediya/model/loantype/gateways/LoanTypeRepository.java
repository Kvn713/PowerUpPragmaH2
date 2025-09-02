package co.com.pragma.crediya.model.loantype.gateways;

import co.com.pragma.crediya.model.loantype.LoanType;
import reactor.core.publisher.Mono;

public interface LoanTypeRepository {

    Mono<LoanType> getById(Long id);

    Mono<LoanType> getName(String name);

}
