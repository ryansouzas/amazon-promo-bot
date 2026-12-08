package com.ryansouzas.amazon_promo_bot.controller;

import com.ryansouzas.amazon_promo_bot.service.PromotionService;
import com.ryansouzas.amazon_promo_bot.service.enums.PublicationResult;
import com.ryansouzas.amazon_promo_bot.service.exceptions.PublicationInProgressException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/promotions")
public class PromotionController {

    public final PromotionService promotionService;


    @PostMapping("/test")
    public ResponseEntity<Void> sendTest() {

        PublicationResult result = promotionService.publishPromotions();

        if (result == PublicationResult.SKIPPED_ALREADY_RUNNING) {
            throw new PublicationInProgressException("Publication already in progress");
        }

        return ResponseEntity.noContent().build();
    }
}
