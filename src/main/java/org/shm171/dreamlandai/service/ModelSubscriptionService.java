package org.shm171.dreamlandai.service;

import lombok.AllArgsConstructor;
import org.shm171.dreamlandai.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ModelSubscriptionService {
    private final ModelDiscoveryService modelDiscoveryService;
    private final SubscriptionRepository subscriptionRepository;
    public void updateSubscription() {

    }
}
