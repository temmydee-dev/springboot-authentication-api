package com.meetDotun.authBackend.repository;

import com.meetDotun.authBackend.model.PasswordResetToken;
import com.meetDotun.authBackend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);

    void deleteByUser(User user);
}
