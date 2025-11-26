// backend/src/main/java/com/sp500/patternpro/service/SubscriptionService.java
package com.sp500.patternpro.service;

import com.sp500.patternpro.entity.Subscription;
import com.sp500.patternpro.entity.User;
import com.sp500.patternpro.enums.  Plan;
import com.sp500.patternpro.repository.SubscriptionRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepo;

    public boolean isActive(User user) {
        return subscriptionRepo.findByUserAndEndDateAfter(user, LocalDate.now()).isPresent();
    }

    public boolean hasProWatchlist(User user) {
        // For demo – assume active subscription = pro watchlist allowed
        return isActive(user);
    }
}