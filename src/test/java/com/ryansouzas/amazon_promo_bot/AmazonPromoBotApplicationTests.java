package com.ryansouzas.amazon_promo_bot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(properties = {
		"telegram.bot.token=test-token",
		"telegram.bot.chat-id=-123"
})
@ActiveProfiles("test")
class AmazonPromoBotApplicationTests {

	@Test
	void contextLoads() {
	}

}
