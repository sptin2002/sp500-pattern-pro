// backend/src/main/java/com/sp500/patternpro/repository/SubscriptionRepository.java
package com.sp500.patternpro.repository;

import com.sp500.patternpro.entity.Subscription;
import com.sp500.patternpro.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    Optional<Subscription> findByUserAndEndDateAfter(User user, LocalDate date);
}