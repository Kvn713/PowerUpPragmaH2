package co.com.pragma.crediya.model.status.gateways;

import co.com.pragma.crediya.model.status.Status;
import reactor.core.publisher.Mono;

public interface StatusRepository {

    Mono<Status> getById(Long id);

}
