package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI studentManagementOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Gestion des Étudiants (Student Management)")
                        .description("TP 6 : Documentation interactive d'une API RESTful Spring Boot 3 avec OpenAPI 3 et Swagger UI.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Mohamed Amine El Hezzam")
                                .email("Mohamedamine.Elhezzam@emsi-edu.ma"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }
}

