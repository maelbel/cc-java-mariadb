package com.dawan.medical_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.info.Info;

/**
 * OpenAPI/Swagger configuration for the Medical API.
 * Exposes API metadata and enables the Swagger UI provided by springdoc.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI medicalApiOpenAPI() {
    SecurityScheme bearer = new SecurityScheme()
        .type(SecurityScheme.Type.HTTP)
        .scheme("bearer")
        .bearerFormat("JWT");

    return new OpenAPI()
        .components(new Components().addSecuritySchemes("bearerAuth", bearer))
        .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
        .info(new Info()
            .title("Medical API")
            .description("REST API for managing consultations, patients, medecins, medicaments and prescriptions.")
            .version("v1.0.0")
            .contact(new Contact().name("Mael B.").email("mael.belliard@laposte.net")));
    }
}
