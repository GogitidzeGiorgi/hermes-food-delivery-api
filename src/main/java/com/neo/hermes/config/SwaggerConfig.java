package com.neo.hermes.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.*;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("\uD83C\uDF55\uD83E\uDEBD Hermes (Food Delivery API)")
                        .version("1.0")
                        .description("Order food from your favorite restaurants"));
    }
}