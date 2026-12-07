package com.ryansouzas.amazon_promo_bot.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "telegram.bot")
public record TelegramProperties(
        @NotBlank String token,
        @NotBlank String chatId
) {
}
