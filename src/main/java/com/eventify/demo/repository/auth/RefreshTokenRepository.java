package com.eventify.demo.repository.auth;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventify.demo.model.auth.RefreshToken;
import com.eventify.demo.model.auth.User;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
  Optional<RefreshToken> findByToken(String token);
  int deleteByUser(User user);
}
