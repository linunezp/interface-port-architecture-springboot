package cl.coordinador.interface_port_architecture_springboot.infrastructure.config;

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
                .title("Interface Port Architecture API")
                .version("1.0.0")
                .description("RESTful API for User Management using Hexagonal Architecture with Spring Boot. " +
                           "This API demonstrates clean architecture principles with clear separation of concerns " +
                           "between domain, application, and infrastructure layers.")
                .contact(new Contact()
                    .name("Development Team")
                    .email("dev@coordinador.cl")
                    .url("https://coordinador.cl"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}