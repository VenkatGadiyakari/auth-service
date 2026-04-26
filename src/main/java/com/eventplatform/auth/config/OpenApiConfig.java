package com.eventplatform.auth.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Auth Service")
                        .description("Handles user registration, login, JWT token issuance, refresh, and logout. " +
                                "Tokens issued here are used as Bearer tokens by the order-service and " +
                                "decoded into X-User-Id headers by the other services.")
                        .version("1.0.0"));
    }
}
