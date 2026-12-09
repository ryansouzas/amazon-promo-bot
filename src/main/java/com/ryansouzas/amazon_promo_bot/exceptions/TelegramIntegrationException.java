package com.ryansouzas.amazon_promo_bot.exceptions;

/**
 * Intentionally has no constructor taking a cause: the underlying HTTP client
 * exceptions can carry the request URL, which contains the bot token.
 */
public class TelegramIntegrationException extends RuntimeException {
    public TelegramIntegrationException(String message) {
        super(message);
    }
}
