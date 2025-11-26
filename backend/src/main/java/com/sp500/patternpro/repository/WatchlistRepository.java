// backend/src/main/java/com/sp500/patternpro/repository/WatchlistRepository.java
package com.sp500.patternpro.repository;

import com.sp500.patternpro.entity.User;
import com.sp500.patternpro.entity.WatchlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WatchlistRepository extends JpaRepository<WatchlistItem, Long> {
    List<WatchlistItem> findByUser(User user);
    long countByUser(User user);
    void deleteByUserAndTicker(User user, String ticker);
}