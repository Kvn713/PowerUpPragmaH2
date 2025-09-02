package co.com.pragma.crediya.api;

import co.com.pragma.crediya.api.dto.CreateApplicationDTO;
import co.com.pragma.crediya.api.dto.ResponseApplicationDTO;
import co.com.pragma.crediya.api.utils.GlobalExceptionHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    @RouterOperation(
            path = "/api/v1/solicitud",
            method = RequestMethod.POST,
            beanClass = Handler.class,
            beanMethod = "application",
            operation = @Operation(
                    operationId = "application",
                    summary = "Appli for a loan",
                    requestBody = @RequestBody(
                            description = "Send user data for appli for a loan",
                            required = true,
                            content = @Content(schema = @Schema(implementation = CreateApplicationDTO.class))
                    ),
                    responses = {
                            @ApiResponse(responseCode = "200",
                                    description = "Application Successful",
                                    content = @Content(schema = @Schema(implementation = ResponseApplicationDTO.class))),
                            @ApiResponse(responseCode = "400",
                                    description = "Bad Request",
                                    content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.class),
                                            examples = @ExampleObject(
                                                    name = "Bad Request",
                                                    value = "Bad Request - document is empty"
                                            )))
                    }
            )
    )
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(POST("/api/v1/solicitud"), handler::application);
    }
}
