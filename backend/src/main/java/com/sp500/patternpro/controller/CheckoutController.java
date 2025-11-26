// backend/src/main/java/com/sp500/patternpro/controller/CheckoutController.java
package com.sp500.patternpro.controller;

import com.sp500.patternpro.entity.User;
import com.sp500.patternpro.service.SubscriptionService;
import com.stripe.Stripe;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/checkout")
@RequiredArgsConstructor
public class CheckoutController {

    private final SubscriptionService subscriptionService;

    @Value("${stripe.secret-key}")
    private String stripeKey;

    @Value("${app.frontend-url:http://localhost}")
    private String frontendUrl;

    @PostMapping("/create")
    public Map<String, String> createSession(
            @RequestBody PlanRequest request,
            @AuthenticationPrincipal User user) throws Exception {

        Stripe.apiKey = stripeKey;

        String priceId = switch (request.plan()) {
            case "THREE_MONTHS" -> "price_3months_id";   // replace with real Stripe price IDs
            case "SIX_MONTHS" -> "price_6months_id";
            case "TWELVE_MONTHS" -> "price_12months_id";
            default -> throw new IllegalArgumentException("Invalid plan");
        };

        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.SUBSCRIPTION)
                .setCustomerEmail(user.getEmail())
                .addLineItem(SessionCreateParams.LineItem.builder()
                        .setPrice(priceId)
                        .setQuantity(1L)
                        .build())
                .setSuccessUrl(frontendUrl + "/success?session_id={CHECKOUT_SESSION_ID}")
                .setCancelUrl(frontendUrl + "/cancel")
                .build();

        Session session = Session.create(params);
        return Map.of("sessionId", session.getId());
    }
}

record PlanRequest(String plan) {}