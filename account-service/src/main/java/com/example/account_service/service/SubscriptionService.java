package com.example.account_service.service;

import com.example.account_service.dto.subscription.SubscriptionResponse;
import com.example.common_lib.dto.PlanDto;
import com.example.common_lib.enums.SubscriptionStatus;

import java.time.Instant;

public interface SubscriptionService {
    void updateSubscription(String id, SubscriptionStatus status, Instant periodStart, Instant periodEnd, Boolean cancelAtPeriodEnd, Long planId);

    void cancelSubscription(String id);

    void activateSubscription(Long userId, Long planId, String subscriptionId, String customerId);

    void markSubscriptionPastDue(String subId);


    void renewSubscriptionPeriod(String subId, Instant periodStart, Instant periodEnd);
    PlanDto getCurrentSubscribedPlanByUser();
    SubscriptionResponse getCurrentSubscription();
}
