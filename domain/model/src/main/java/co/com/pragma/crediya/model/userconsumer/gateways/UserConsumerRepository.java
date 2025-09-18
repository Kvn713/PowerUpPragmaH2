package co.com.pragma.crediya.model.userconsumer.gateways;

import co.com.pragma.crediya.model.userconsumer.UserConsumer;
import reactor.core.publisher.Mono;

public interface UserConsumerRepository {

    Mono<UserConsumer> getClientByDocument(String document, String token);

}
