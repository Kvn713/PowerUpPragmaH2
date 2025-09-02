package co.com.pragma.crediya.model.application.gateways;

import co.com.pragma.crediya.model.application.Application;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface ApplicationRepository {

    Mono<Application> save(Application application);

    // Mono<Boolean> existUser(UUID document);
}
