package com.sicredi.channel.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI channelOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Channel API - Preferências de Canal")
                        .description("API para gerenciamento de preferências de canal de comunicação")
                        .version("1.0.0"));
    }
}
