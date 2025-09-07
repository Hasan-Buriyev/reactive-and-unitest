package oss.com.react_and_unitest.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI reactiveApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Reactive Java Test API")
                        .version("v1")
                        .description("WebFlux + R2DBC sample API"))
                .components(new Components()
                        // Basic auth
                        .addSecuritySchemes("basicAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("basic"))
                        // Bearer (JWT) auth
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
        // Eslatma: agar barcha endpointlarga majburiy qo'llamoqchi bo'lsangiz,
        // .addSecurityItem(new SecurityRequirement().addList("basicAuth"))
        // .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
        // ni ham qo'shishingiz mumkin. Odatda per-endpoint @SecurityRequirement bilan qulayroq.
    }
}
