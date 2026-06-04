package com.jobportal.website.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

                .info(

                        new Info()

                                .title("Job Portal API")

                                .version("1.0")

                                .description(
                                        "REST APIs for Job Portal System"
                                )

                                .contact(

                                        new Contact()

                                                .name("Harshita Patidar")

                                                .email("harshita@gmail.com")
                                )
                );
    }
}