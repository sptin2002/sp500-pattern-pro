// backend/src/main/java/com/sp500/patternpro/entity/WatchlistItem.java
package com.sp500.patternpro.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "watchlist", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "ticker"}))
@Getter @Setter @NoArgsConstructor
public class WatchlistItem {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    private User user;

    private String ticker;

    private LocalDateTime addedAt = LocalDateTime.now();
}