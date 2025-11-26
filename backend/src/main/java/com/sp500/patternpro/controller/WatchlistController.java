// backend/src/main/java/com/sp500/patternpro/controller/WatchlistController.java
package com.sp500.patternpro.controller;

import com.sp500.patternpro.entity.User;
import com.sp500.patternpro.entity.WatchlistItem;
import com.sp500.patternpro.service.WatchlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/watchlist")
@RequiredArgsConstructor
public class WatchlistController {

    private final WatchlistService watchlistService;

    @GetMapping
    public List<String> getWatchlist(@AuthenticationPrincipal User user) {
        return watchlistService.getTickers(user);
    }

    @PostMapping("/{ticker}")
    public void add(@PathVariable String ticker, @AuthenticationPrincipal User user) {
        watchlistService.addTicker(user, ticker.toUpperCase());
    }

    @DeleteMapping("/{ticker}")
    public void remove(@PathVariable String ticker, @AuthenticationPrincipal User user) {
        watchlistService.removeTicker(user, ticker.toUpperCase());
    }
}