package br.com.postech.challenge.restaurantech.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@OpenAPIDefinition
@Configuration
public class OpenApiConfig {

    final String securitySchemeName = "bearerAuth";
    
    @Bean
    public OpenAPI restaurantech() {
        return new OpenAPI()
            .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
            .components(
                new Components()
                    .addSecuritySchemes(securitySchemeName,
                        new SecurityScheme()
                            .name(securitySchemeName)
                            .type(SecurityScheme.Type.HTTP)
                            .scheme("bearer")
                            .bearerFormat("JWT")
                    )
            )
            .info(
                new Info()
                    .title("Restaurantech API")
                    .description("API desenvolvida para projeto PosTech ADJ - Fase 1")
                    .version("v1.0.0")
                    .license(
                        new License()
                            .name("Apache 2.0")
                            .url("")   
                    )
            );
    }
}
