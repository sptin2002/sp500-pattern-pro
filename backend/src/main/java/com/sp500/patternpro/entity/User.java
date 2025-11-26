// backend/src/main/java/com/sp500/patternpro/entity/User.java
package com.sp500.patternpro.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String name;
    private String password;
    private String authProvider; // GOOGLE, APPLE, FACEBOOK, null for email
    private String providerId;

    private boolean emailVerified = false;

    @Column(updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}