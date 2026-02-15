package com.subscriptionflow.backend.service;

import com.stripe.exception.StripeException;
import com.subscriptionflow.backend.dto.SubscriptionRequestDto;
import com.subscriptionflow.backend.entity.Client;
import com.subscriptionflow.backend.entity.User;
import com.subscriptionflow.backend.repository.ClientRepository;
import com.subscriptionflow.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final StripeService stripeService;
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public String initiateSubscription(SubscriptionRequestDto request) throws StripeException {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Client client = clientRepository
                .findByIdAndOrganizationId(request.getClientId(), user.getOrganization().getId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        // Success and Cancel URLs - ideally from config
        String successUrl = "http://localhost:3000/dashboard/subscriptions/success";
        String cancelUrl = "http://localhost:3000/dashboard/subscriptions/cancel";

        return stripeService.createCheckoutSession(client, request.getPriceId(), successUrl, cancelUrl);
    }
}
