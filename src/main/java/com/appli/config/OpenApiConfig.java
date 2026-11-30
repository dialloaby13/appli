package com.appli.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("E-commerce APPLI - REST API")
                        .version("1.0.0")
                        .description("""
                    API REST de gestion d'une plateforme e-commerce - APPLI.

                    Fonctionnalités :
                    - Gestion des clients
                    - Gestion des produits
                    - Gestion des commandes
                    - Gestion des stocks
                    """)
                        .contact(new Contact()
                                .name("E-commerce Support")
                                .email("abydiallo-support@appli.sn"))
                        .license(new License()
                                .name("Apache 2.0")
                        )
                );
    }
}