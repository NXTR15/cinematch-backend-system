package com.abieldev.cinematch.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
/**
 * Setup OpenAPI name and version
 * TODO : EDIT THESE VALUES
 */
@OpenAPIDefinition(
        info = @Info(
                title = "Student Pathfinder API",
                version = "1.0",
                contact = @io.swagger.v3.oas.annotations.info.Contact(
                        name = "Enigma Camp",
                        url = "https://enigmacamp.com"
                )
        ),
        security = @SecurityRequirement(name = "Bearer Authentication")
)
/**
 * Setup Bearer Authentication
 */
@SecurityScheme(
        name = "Bearer Authentication",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class OpenAPIConfig
{

}
