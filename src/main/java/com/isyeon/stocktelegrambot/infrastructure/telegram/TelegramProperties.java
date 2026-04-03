package com.isyeon.stocktelegrambot.infrastructure.telegram;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "telegram")
public class TelegramProperties {
    private Bot bot = new Bot();
    private Auth auth = new Auth();

    @Getter
    @Setter
    public static class Bot {
        private String token;
        private String name;
    }

    @Getter
    @Setter
    public static class Auth {
        private Long allowedId;
    }
}
