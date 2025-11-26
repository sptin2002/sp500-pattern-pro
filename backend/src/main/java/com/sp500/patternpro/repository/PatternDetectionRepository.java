// backend/src/main/java/com/sp500/patternpro/repository/PatternDetectionRepository.java
package com.sp500.patternpro.repository;

import com.sp500.patternpro.entity.PatternDetection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface PatternDetectionRepository extends JpaRepository<PatternDetection, Long> {

    @Query("SELECT p FROM PatternDetection p WHERE p.detectedDate = :date ORDER BY p.confidence DESC LIMIT 10")
    List<PatternDetection> findTop10ByDetectedDateOrderByConfidenceDesc(LocalDate date);
}