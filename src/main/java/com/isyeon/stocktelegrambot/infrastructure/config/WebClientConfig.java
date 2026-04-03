package com.isyeon.stocktelegrambot.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient goldWebClient() {
        return WebClient.builder()
                .baseUrl("https://www.alphavantage.co")
                .build();
    }
}
