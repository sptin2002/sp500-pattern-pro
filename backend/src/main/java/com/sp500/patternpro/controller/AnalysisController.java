// backend/src/main/java/com/sp500/patternpro/controller/AnalysisController.java
package com.sp500.patternpro.controller;

import com.sp500.patternpro.service.PatternAnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/analysis")
@RequiredArgsConstructor
public class AnalysisController {

    private final PatternAnalysisService analysisService;

    @GetMapping("/today")
    public List<?> getToday() {
        return analysisService.getTodayTopPatterns();
    }

    @GetMapping("/ticker/{ticker}")
    public Object getTicker(@PathVariable String ticker) {
        return analysisService.getPatternForTicker(ticker.toUpperCase());
    }
}