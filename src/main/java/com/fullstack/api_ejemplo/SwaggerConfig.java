package com.fullstack.api_ejemplo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
      return new OpenAPI()
        .info(new Info()
          .title("API de mi tienda")
          .version("1.0.0")
          .description("Documentación de la API de ejemplo en Spring Boot")
          .contact(new Contact()
            .name("Lucas Quintanilla")
            .email("luca.quintanilla@profesor..duoc.cl")
          )
        );
    }
}
