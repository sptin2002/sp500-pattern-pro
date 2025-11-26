// backend/src/main/java/com/sp500/patternpro/entity/PatternDetection.java
package com.sp500.patternpro.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pattern_detections")
@Getter @Setter @NoArgsConstructor
public class PatternDetection {
    @Id @GeneratedValue
    private Long id;

    private String ticker;
    private String patternCode;
    private double confidence;
    private Double entryPrice;
    private Double targetPrice;
    private Double stopPrice;
    private LocalDate detectedDate;
    private LocalDateTime createdAt = LocalDateTime.now();
}