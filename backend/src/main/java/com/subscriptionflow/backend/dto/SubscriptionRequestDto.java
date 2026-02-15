package com.subscriptionflow.backend.dto;

import lombok.Data;

@Data
public class SubscriptionRequestDto {
    private Long clientId;
    private String priceId; // Stripe Price ID
}
