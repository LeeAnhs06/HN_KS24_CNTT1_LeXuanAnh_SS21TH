package com.example.base_spring_boot.models.services;

import com.example.base_spring_boot.models.entities.RefreshToken;
import com.example.base_spring_boot.models.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IRefreshTokenService extends JpaRepository<RefreshToken, Long> {

    RefreshToken createRefreshToken(Long userId);

    RefreshToken createRefreshToken(User user);

    Optional<RefreshToken> findByToken(String token);

    void verifyExpiration(RefreshToken token);


}
