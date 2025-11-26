// backend/src/main/java/com/sp500/patternpro/entity/Subscription.java
package com.sp500.patternpro.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import com.sp500.patternpro.enums.Plan;

@Entity
@Table(name = "subscriptions")
@Getter @Setter @NoArgsConstructor
public class Subscription {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private User user;

    @Enumerated(EnumType.STRING)
    private Plan plan; // THREE_MONTHS, SIX_MONTHS, TWELVE_MONTHS

    private LocalDate startDate;
    private LocalDate endDate;
    private String stripeSubscriptionId;
    private String status = "ACTIVE";
}