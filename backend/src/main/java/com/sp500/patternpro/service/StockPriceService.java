// backend/src/main/java/com/sp500/patternpro/service/StockPriceService.java
package com.sp500.patternpro.service;

import com.sp500.patternpro.entity.StockPrice;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StockPriceService {

    // Mock data for demo
    public List<StockPrice> getPrices(String ticker) {
        List<StockPrice> list = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            StockPrice sp = new StockPrice();
            sp.setClose(150 + Math.random() * 50);
            list.add(sp);
        }
        return list;
    }
}