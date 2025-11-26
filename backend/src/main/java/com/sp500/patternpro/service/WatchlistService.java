// backend/src/main/java/com/sp500/patternpro/service/WatchlistService.java
package com.sp500.patternpro.service;

import com.sp500.patternpro.entity.User;
import com.sp500.patternpro.entity.WatchlistItem;
import com.sp500.patternpro.repository.WatchlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final SubscriptionService subscriptionService;

    public List<String> getTickers(User user) {
        return watchlistRepository.findByUser(user).stream()
                .map(WatchlistItem::getTicker)
                .toList();
    }

    public void addTicker(User user, String ticker) {
        long currentCount = watchlistRepository.countByUser(user);
        long maxAllowed = subscriptionService.hasProWatchlist(user) ? 80 : 20;

        if (currentCount >= maxAllowed) {
            throw new RuntimeException("Watchlist limit reached. Upgrade to Pro Watchlist.");
        }

        WatchlistItem item = new WatchlistItem();
        item.setUser(user);
        item.setTicker(ticker);
        watchlistRepository.save(item);
    }

    public void removeTicker(User user, String ticker) {
        watchlistRepository.deleteByUserAndTicker(user, ticker);
    }
}