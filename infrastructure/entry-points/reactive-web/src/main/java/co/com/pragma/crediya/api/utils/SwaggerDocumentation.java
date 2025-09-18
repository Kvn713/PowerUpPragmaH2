package co.com.pragma.crediya.api.utils;

import co.com.pragma.crediya.api.Handler;
import co.com.pragma.crediya.api.dto.CreateApplicationDTO;
import co.com.pragma.crediya.api.dto.ResponseApplicationDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class SwaggerDocumentation {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/v1/solicitud",
                    method = RequestMethod.POST,
                    beanClass = Handler.class,
                    beanMethod = "application",
                    operation = @Operation(
                            operationId = "application",
                            summary = "Appli for a loan",
                            security = @SecurityRequirement(name = "bearerAuth"),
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
                                            content = @Content(schema = @Schema(implementation = RequestValidator.class),
                                                    examples = @ExampleObject(
                                                            name = "Bad Request",
                                                            value = "Bad Request - document is empty"
                                                    )))
                            }
                    )
            ),
            @RouterOperation(
                    path = "/api/v1/solicitudes",
                    method = RequestMethod.GET,
                    beanClass = Handler.class,
                    beanMethod = "getApplications",
                    operation = @Operation(
                            operationId = "getApplications",
                            summary = "Get all loan applications",
                            security = @SecurityRequirement(name = "bearerAuth"),
                            description = "Returns a list of all loan applications in the system",
                            responses = {
                                    @ApiResponse(responseCode = "200",
                                            description = "Successful operation",
                                            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ResponseApplicationDTO.class)))),
                                    @ApiResponse(responseCode = "401",
                                            description = "Unauthorized - Token required"),
                                    @ApiResponse(responseCode = "500",
                                            description = "Internal server error")
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> swaggerDoc() {
        return route(RequestPredicates.GET("/__swagger_dummy__/"), req ->
                ServerResponse.ok().build());
    }

    @Bean
    public OpenAPI customOpenAPI() {
        String securitySchemeName = "bearerAuth";
        return new OpenAPI()
                .addSecurityItem(new io.swagger.v3.oas.models.security.SecurityRequirement().addList(securitySchemeName))  // aquí creamos instancia
                .components(
                        new Components()
                                .addSecuritySchemes(securitySchemeName,
                                        new SecurityScheme()
                                                .name(securitySchemeName)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                )
                );
    }
}
