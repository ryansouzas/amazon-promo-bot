package com.ryansouzas.amazon_promo_bot.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.bind.validation.BindValidationException;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.assertj.core.api.Assertions.assertThat;

class TelegramPropertiesTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(TelegramConfig.class);

    @Test
    void shouldFailToStartWhenTokenIsMissing() {
        contextRunner
                .withPropertyValues("telegram.bot.chat-id=-123")
                .run(context -> {
                    assertThat(context).hasFailed();
                    assertThat(context.getStartupFailure())
                            .rootCause()
                            .isInstanceOf(BindValidationException.class)
                            .hasMessageContaining("telegram.bot.token");
                });
    }

    @Test
    void shouldFailToStartWhenChatIdIsBlank() {
        // Blank is what the empty placeholder default produces when TELEGRAM_CHAT_ID is not set
        contextRunner
                .withPropertyValues(
                        "telegram.bot.token=test-token",
                        "telegram.bot.chat-id=")
                .run(context -> {
                    assertThat(context).hasFailed();
                    assertThat(context.getStartupFailure())
                            .rootCause()
                            .isInstanceOf(BindValidationException.class)
                            .hasMessageContaining("telegram.bot.chatId");
                });
    }

    @Test
    void shouldBindPropertiesWhenTokenAndChatIdAreSet() {
        contextRunner
                .withPropertyValues(
                        "telegram.bot.token=test-token",
                        "telegram.bot.chat-id=-123")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    TelegramProperties properties = context.getBean(TelegramProperties.class);
                    assertThat(properties.token()).isEqualTo("test-token");
                    assertThat(properties.chatId()).isEqualTo("-123");
                });
    }
}
