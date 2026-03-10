package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.subsription.CheckoutRequest;
import com.example.LovableApplication.dto.subsription.CheckoutResponse;
import com.example.LovableApplication.dto.subsription.PortalResponse;
import com.example.LovableApplication.dto.subsription.SubscriptionResponse;
import com.example.LovableApplication.enums.SubscriptionStatus;
import org.jspecify.annotations.Nullable;

import java.time.Instant;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription();

    void activateSubscription(Long userId, Long planId, String subscriptionId, String customerId);

    void updateSubscription(String gatewaySubscriptionId, SubscriptionStatus status, Instant periodStart, Instant periodEnd, Boolean cancelAtPeriodEnd, Long planId);

    void cancelSubscription(String gatewaySubscriptionId);

    void renewSubscriptionPeriod(String subId, Instant periodStart, Instant periodEnd);

    void markSubscriptionPastDue(String subId);

    boolean canCreateNewProject();
}