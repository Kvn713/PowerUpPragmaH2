package co.com.pragma.crediya.model.application.gateways;

import co.com.pragma.crediya.model.application.Application;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

public interface ApplicationRepository {

    Mono<Application> save(Application application);

    Flux<Application> filterApplication(int offset, int size, Long idLoanType, Long idStatus);
}
