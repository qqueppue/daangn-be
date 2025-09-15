package com.example.daangn_be.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.Components;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .components(new Components())
            .info(apiInfo());
    }
    
    private Info apiInfo() {
        return new Info()
            .title("Daangn API")
            .version("1.0.0")
            .description("Daangn API 문서")
            .termsOfService("http://localhost:8080");
    }
}