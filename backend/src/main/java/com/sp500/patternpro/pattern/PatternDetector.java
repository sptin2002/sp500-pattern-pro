package com.sp500.patternpro.pattern;

import com.sp500.patternpro.entity.PatternDetection;
import com.sp500.patternpro.entity.StockPrice;

import java.util.List;
import java.util.Optional;

public interface PatternDetector {
    String getCode();
    String getName();
    Optional<PatternDetection> detect(String ticker, List<StockPrice> prices);
}