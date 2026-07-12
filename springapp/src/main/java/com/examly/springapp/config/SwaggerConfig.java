package com.examly.springapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI digitalLockerOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Digital Locker System API")
                        .version("1.0")
                        .description("REST API Documentation for Digital Locker System")
                        .contact(new Contact()
                                .name("Examly")
                                .email("support@examly.com")));
    }
}