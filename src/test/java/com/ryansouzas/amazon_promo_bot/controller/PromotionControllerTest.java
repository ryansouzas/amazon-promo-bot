package com.ryansouzas.amazon_promo_bot.controller;

import com.ryansouzas.amazon_promo_bot.config.SecurityConfig;
import com.ryansouzas.amazon_promo_bot.service.PromotionService;
import com.ryansouzas.amazon_promo_bot.service.enums.PublicationResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PromotionController.class)
@Import(SecurityConfig.class)
@TestPropertySource(properties = {
        "app.security.username=api-user",
        "app.security.password=api-secret"
})
class PromotionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PromotionService promotionService;

    @Test
    void returns401WithoutCredentials() throws Exception {
        mockMvc.perform(post("/promotions/test"))
                .andExpect(status().isUnauthorized());

        verify(promotionService, never()).publishPromotions();
    }

    @Test
    void returns401WithWrongPassword() throws Exception {
        mockMvc.perform(post("/promotions/test").with(httpBasic("api-user", "wrong")))
                .andExpect(status().isUnauthorized());

        verify(promotionService, never()).publishPromotions();
    }

    @Test
    void returns204WithCorrectCredentialsAndPublishesOnce() throws Exception {
        when(promotionService.publishPromotions()).thenReturn(PublicationResult.COMPLETED);

        mockMvc.perform(post("/promotions/test").with(httpBasic("api-user", "api-secret")))
                .andExpect(status().isNoContent());

        verify(promotionService).publishPromotions();
    }

    @Test
    void returns409WhenPublicationIsAlreadyRunning() throws Exception {
        when(promotionService.publishPromotions()).thenReturn(PublicationResult.SKIPPED_ALREADY_RUNNING);

        mockMvc.perform(post("/promotions/test").with(httpBasic("api-user", "api-secret")))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.error").value("Publication in progress"))
                .andExpect(jsonPath("$.message").value("Publication already in progress"))
                .andExpect(jsonPath("$.path").value("/promotions/test"))
                .andExpect(jsonPath("$.timestamp").exists());

        verify(promotionService).publishPromotions();
    }
}
