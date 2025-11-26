// backend/src/main/java/com/sp500/patternpro/service/PatternAnalysisService.java
package com.sp500.patternpro.service;

import com.sp500.patternpro.entity.PatternDetection;
import com.sp500.patternpro.pattern.PatternDetector;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class PatternAnalysisService {

    private final List<PatternDetector> detectors;
    private final StockPriceService stockPriceService;

    public List<PatternDetection> getTodayTopPatterns() {
        // For demo: return mock top 10 (no repository available in this module)
        return Collections.emptyList();
    }

    public PatternDetection getPatternForTicker(String ticker) {
        return detectors.stream()
                .flatMap(d -> d.detect(ticker, stockPriceService.getPrices(ticker)).stream())
                .findFirst()
                .orElse(null);
    }
}