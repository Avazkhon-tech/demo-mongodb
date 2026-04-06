package uz.avazxon.demomongodb.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI demoMongoDbOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Demo MongoDB API")
                        .description("MongoDB demo API built with Spring Boot")
                        .version("v1")
                        .contact(new Contact()
                                .name("Avazxon Nazirov")
                                .email("avazxonnazirov334@gmail.com")));
    }

    @Bean
    public GroupedOpenApi publicApiGroup() {
        return GroupedOpenApi.builder()
                .group("public-api")
                .pathsToMatch("/api/v1/**")
                .build();
    }
}

