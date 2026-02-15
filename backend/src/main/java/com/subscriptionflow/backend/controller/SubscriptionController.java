package com.subscriptionflow.backend.controller;

import com.stripe.exception.StripeException;
import com.subscriptionflow.backend.dto.ApiResponse;
import com.subscriptionflow.backend.dto.SubscriptionRequestDto;
import com.subscriptionflow.backend.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> createSubscription(@RequestBody SubscriptionRequestDto request) {
        try {
            String checkoutUrl = subscriptionService.initiateSubscription(request);
            return ResponseEntity.ok(ApiResponse.success(checkoutUrl, "Checkout session created"));
        } catch (StripeException e) {
            return ResponseEntity.internalServerError().body(ApiResponse.error(e.getMessage()));
        }
    }
}
