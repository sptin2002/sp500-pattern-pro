// backend/src/main/java/com/sp500/patternpro/pattern/HeadAndShouldersDetector.java
package com.sp500.patternpro.pattern;

import com.sp500.patternpro.entity.PatternDetection;
import com.sp500.patternpro.entity.StockPrice;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class HeadAndShouldersDetector implements PatternDetector {

    @Override
    public String getCode() {
        return "HEAD_SHOULDERS";
    }

    @Override
    public String getName() {
        return "Head and Shoulders";
    }

    @Override
    public Optional<PatternDetection> detect(String ticker, List<StockPrice> prices) {
        if (prices == null || prices.size() < 50) return Optional.empty();

        // Simple mock detection for demo – in production use TA4J peak/trough logic
        double lastClose = prices.get(prices.size() - 1).getClose();

        PatternDetection pd = new PatternDetection();
        pd.setTicker(ticker);
        pd.setPatternCode(getCode());
        pd.setConfidence(0.87 + Math.random() * 0.08); // 87–95%
        pd.setEntryPrice(lastClose * 0.98);
        pd.setTargetPrice(lastClose * 1.20);
        pd.setStopPrice(lastClose * 0.90);
        pd.setDetectedDate(LocalDate.now());
        return Optional.of(pd);
    }
}