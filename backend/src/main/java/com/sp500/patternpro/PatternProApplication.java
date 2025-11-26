// backend/src/main/java/com/sp500/patternpro/PatternProApplication.java
package com.sp500.patternpro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PatternProApplication {
    public static void main(String[] args) {
        SpringApplication.run(PatternProApplication.class, args);
        System.out.println("\n" +
            "   _____ _____ _____ _____    _____         _ _   \n" +
            "  |   __|  _  |     |  |  |  |  _  |___ ___|_| |_ \n" +
            "  |__   |   __| | | |    -|  |   __|  _| . | |  _|\n" +
            "  |_____|__|  |_|_|_|__|__|  |__|  |_| |___|_|_|  \n" +
            "  SP500 Pattern Pro – Hong Kong Edition\n" +
            "  http://localhost – Ready to make money!\n");
    }
}