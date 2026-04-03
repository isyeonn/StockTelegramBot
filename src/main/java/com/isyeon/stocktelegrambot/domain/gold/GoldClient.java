package com.isyeon.stocktelegrambot.domain.gold;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
@RequiredArgsConstructor
public class GoldClient {
    private final WebClient goldWebClient;

    @Value("${alpha.vantage.api.key}")
    private String apiKey;

    public String fetchInternationalPrice() {
        return goldWebClient.get()
                .uri(uri -> uri.path("/query")
                        .queryParam("function", "CURRENCY_EXCHANGE_RATE")
                        .queryParam("from_currency", "XAU")
                        .queryParam("to_currency", "USD")
                        .queryParam("apikey", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
