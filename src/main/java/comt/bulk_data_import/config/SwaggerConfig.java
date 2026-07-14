package comt.bulk_data_import.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("Bulk Data Import API")

                        .version("1.0")

                        .description("Bulk CSV/Excel Import & Validation System")

                        .contact(new Contact()

                                .name("Praveena Prasath")

                                .email("praveena@gmail.com")))

                .externalDocs(new ExternalDocumentation()

                        .description("Spring Boot Documentation"));

    }

}