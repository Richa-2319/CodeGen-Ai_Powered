package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.subsription.CheckoutRequest;
import com.example.LovableApplication.dto.subsription.CheckoutResponse;
import com.example.LovableApplication.dto.subsription.PortalResponse;
import com.stripe.model.StripeObject;

import java.util.Map;

public interface PaymentProcessor {

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request);

    PortalResponse openCustomerPortal();

    void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata);
}
