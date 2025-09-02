package co.com.pragma.crediya.api;

import co.com.pragma.crediya.api.dto.CreateApplicationDTO;
import co.com.pragma.crediya.api.mapper.ApplicationDTOMapper;
import co.com.pragma.crediya.api.utils.GlobalExceptionHandler;
import co.com.pragma.crediya.model.application.Application;
import co.com.pragma.crediya.usecase.creditinfo.ApplicationUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class Handler {

    private final ApplicationUseCase applicationUseCase;
    private final ApplicationDTOMapper applicationDTOMapper;
    private final GlobalExceptionHandler exceptionHandler;

    public Mono<ServerResponse> application(ServerRequest serverRequest) {
        log.trace("New Application");
        return serverRequest.bodyToMono(CreateApplicationDTO.class)
                .doOnNext(data -> log.info("Obtain request data: {}", data))
                .flatMap(exceptionHandler::exceptionHandler)
                .map(applicationDTOMapper::toModel)
                .flatMap(applicationUseCase::newCredit)
                .doOnSuccess(next -> log.info("Saved apply for loan: {}", next))
                .flatMap(value -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(applicationDTOMapper.toResponse(value)))
                .doOnError(error -> log.error("Failed process, apply for loan failed: ", error.getCause()))
                .onErrorResume(e -> ServerResponse.status(HttpStatus.BAD_REQUEST)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(e.getMessage()));
    }

}
