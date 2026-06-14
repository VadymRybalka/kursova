package ua.opnu.labwork2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("REST API системи управління медичною клінікою")
                        .version("1.0.0")
                        .description("REST API для автоматизації роботи медичної клініки. " +
                                "Забезпечує повний CRUD для лікарів та пацієнтів, " +
                                "валідацію вхідних даних та централізовану обробку виключень. " +
                                "Використані технології: Spring Boot 4, Spring Data JPA, PostgreSQL, Lombok, Springdoc OpenAPI.")
                        .contact(new Contact()
                                .name("Кафедра комп'ютерних систем ОНПУ")
                                .email("support@op.edu.ua")
                                .url("https://op.edu.ua"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://springdoc.org")));
    }
}
