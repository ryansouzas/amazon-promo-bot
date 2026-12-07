package com.ryansouzas.amazon_promo_bot.source;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.assertj.core.api.Assertions.assertThat;

class ProductSourceSelectionTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(FakeProductSource.class);

    @Test
    void shouldRegisterFakeSourceWhenSourceTypeIsFake() {
        contextRunner
                .withPropertyValues("app.source.type=fake")
                .run(context -> assertThat(context)
                        .hasSingleBean(ProductSource.class)
                        .hasSingleBean(FakeProductSource.class));
    }

    @Test
    void shouldNotRegisterFakeSourceWhenSourceTypeIsMissing() {
        contextRunner
                .run(context -> assertThat(context)
                        .hasNotFailed()
                        .doesNotHaveBean(ProductSource.class));
    }

    @Test
    void shouldNotRegisterFakeSourceWhenSourceTypeIsAnotherValue() {
        contextRunner
                .withPropertyValues("app.source.type=real")
                .run(context -> assertThat(context)
                        .hasNotFailed()
                        .doesNotHaveBean(ProductSource.class));
    }
}
