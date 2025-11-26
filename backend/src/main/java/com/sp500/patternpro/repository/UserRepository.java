// backend/src/main/java/com/sp500/patternpro/repository/UserRepository.java
package com.sp500.patternpro.repository;

import com.sp500.patternpro.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}