package co.com.pragma.crediya.api;

import co.com.pragma.crediya.api.dto.CreateApplicationDTO;
import co.com.pragma.crediya.api.dto.ResponseApplicationListDTO;
import co.com.pragma.crediya.api.mapper.ApplicationDTOMapper;
import co.com.pragma.crediya.api.utils.RequestValidator;
import co.com.pragma.crediya.usecase.creditinfo.ApplicationUseCase;
import co.com.pragma.crediya.usecase.returnapplitacionslist.ReturnApplicationListUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class Handler {

    private final ApplicationUseCase applicationUseCase;
    private final ReturnApplicationListUseCase returnApplicationListUseCase;
    private final ApplicationDTOMapper applicationDTOMapper;
    private final RequestValidator exceptionHandler;

    @PreAuthorize("hasRole('CLIENTE')")
    public Mono<ServerResponse> application(ServerRequest serverRequest) {
        log.trace("New Application");
        return serverRequest.bodyToMono(CreateApplicationDTO.class)
                .doOnNext(data -> log.info("Obtain request data: {}", data))
                .flatMap(exceptionHandler::exceptionHandler)
                .map(applicationDTOMapper::toModel)
                .flatMap(request -> applicationUseCase.newCredit(request, serverRequest.headers().firstHeader("Authorization")))
                .doOnSuccess(next -> log.info("Saved apply for loan: {}", next))
                .flatMap(value -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(applicationDTOMapper.toResponse(value)))
                .doOnError(error -> log.error("Failed process, apply for loan failed: ", error.getCause()))
                .onErrorResume(e -> ServerResponse.status(HttpStatus.BAD_REQUEST)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(e.getMessage()));
    }

    @PreAuthorize("hasRole('ASESOR')")
    public Mono<ServerResponse> getApplications(ServerRequest serverRequest) {
        log.trace("Get Applications");

        int pageCount = serverRequest.queryParam("pageCount").map(Integer::parseInt).orElse(0);
        int size = serverRequest.queryParam("size").map(Integer::parseInt).orElse(10);
        Long idLoanType = serverRequest.queryParam("idLoanType").map(Long::parseLong).orElse(null);
        Long idStatus = serverRequest.queryParam("idStatus").map(Long::parseLong).orElse(null);

        log.info("GET /api/v1/solicitud page={}, size={}, loanTypeId={}, status={}", pageCount, size, idLoanType, idStatus);

        return returnApplicationListUseCase.applicationList(
                        pageCount,
                        size,
                        idLoanType,
                        idStatus,
                        serverRequest.headers().firstHeader("Authorization"))
                //.map(applicationDTOMapper::toResponse)
                .map(data -> new ResponseApplicationListDTO(
                        data.getId(),
                        data.getAmount(),
                        data.getTerm(),
                        data.getEmail(),
                        data.getName(),
                        data.getLoanType(),
                        data.getInterestRate(),
                        data.getStatus(),
                        data.getSalary(),
                        data.getMonthlyAmount()
                ))
                .collectList()
                .flatMap(value -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(value))
                .doOnError(error -> log.error("Failed process, Get application list failed: ", error.getCause()))
                .onErrorResume(e -> ServerResponse.status(HttpStatus.BAD_REQUEST)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(e.getMessage()));
    }


}
