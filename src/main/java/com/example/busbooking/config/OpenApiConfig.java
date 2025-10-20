package com.example.busbooking.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI busBookingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Bus Ticket Booking API")
                        .description("CRUD API for managing buses in the Bus Booking System")
                        .version("1.0.0"));
    }
}
