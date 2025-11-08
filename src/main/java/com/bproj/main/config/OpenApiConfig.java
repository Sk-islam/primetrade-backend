package com.bproj.main.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Primetrade Backend API")
                        .version("1.0.0")
                        .description("Spring Boot REST API with JWT Authentication and Role-based Access Control"));
    }
}
