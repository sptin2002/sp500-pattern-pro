// backend/src/main/java/com/sp500/patternpro/entity/StockPrice.java
package com.sp500.patternpro.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "stock_prices")
@Getter @Setter @NoArgsConstructor
public class StockPrice {
    @Id @GeneratedValue
    private Long id;

    private String ticker;
    private LocalDate date;
    private double open;
    private double high;
    private double low;
    private double close;
    private long volume;
}