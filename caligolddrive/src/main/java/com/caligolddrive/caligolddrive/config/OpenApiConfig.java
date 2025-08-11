package com.caligolddrive.caligolddrive.config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@SecurityScheme(
        name = "Bearer Authentication",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        scheme = "bearer"
)
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(List.of(
                        new Server().url("http://localhost:8080/api").description("Development Server"),
                        new Server().url("https://api.caligolddrive.com/api").description("Production Server")
                ))
                .info(new Info()
                        .title("CALI GOLD DRIVE API")
                        .description("Premium ride service management system API")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("CALI GOLD DRIVE")
                                .email("admin@caligolddrive.com")
                                .url("https://www.caligolddrive.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
} 