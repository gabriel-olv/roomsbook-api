package br.com.gbrlo.roomsbook.common.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.SpecVersion;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;

@Configuration
public class SpringDocConfig {
    public static final String BEARER_SECURITY_SCHEMA = "bearer-key";

    @Bean
    OpenAPI openApi() {
        return new OpenAPI(SpecVersion.V30)
                .info(new Info()
                        .title("Rooms Book API")
                        .version("v1")
                        .description("API REST para gerenciamento de usuários, quartos e reservas.")
                        .contact(new Contact().name("Gabriel de Oliveira").email("br.gabrieldeoliveira@gmail.com"))
                )
                .components(new Components()
                        .addSecuritySchemes(BEARER_SECURITY_SCHEMA,
                                new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT"))
                )
                .addSecurityItem(new SecurityRequirement().addList(BEARER_SECURITY_SCHEMA));
    }

    @Bean
    OpenApiCustomizer openApiCustomizer() {
        return openApi -> openApi.getPaths().forEach((urlPattern, pathItem) -> {
            if (urlPattern.equals("/api/v1/auth")) {
                pathItem.readOperations().forEach(operation -> operation.setSecurity(Collections.emptyList()));
            }
        });
    }
}
