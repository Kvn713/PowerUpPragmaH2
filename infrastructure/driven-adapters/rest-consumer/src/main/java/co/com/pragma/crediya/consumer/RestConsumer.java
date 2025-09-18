package co.com.pragma.crediya.consumer;

import co.com.pragma.crediya.model.userconsumer.UserConsumer;
import co.com.pragma.crediya.model.userconsumer.gateways.UserConsumerRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class RestConsumer implements UserConsumerRepository {

    private final WebClient client;
    private final String endpoint = "/consult_by_document";

    @CircuitBreaker(name = "getClientByDocument" /*, fallbackMethod = "testGetOk"*/)
    public Mono<UserConsumer> getClientByDocument(String document, String token) {
        return client
                .get()
                .uri(url -> url
                        .path("/consult_by_document")
                        .queryParam("document", document)
                        .build())
                .header(HttpHeaders.AUTHORIZATION, token)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, response ->
                        response.bodyToMono(String.class).defaultIfEmpty("")
                                .flatMap(bodyError -> Mono.error(new Throwable(bodyError))))
                .onStatus(HttpStatusCode::is5xxServerError, response ->
                        response.bodyToMono(String.class).defaultIfEmpty("")
                                .flatMap(bodyError -> Mono.error(new Throwable(bodyError))))
                .bodyToMono(UserConsumer.class);
    }

}
