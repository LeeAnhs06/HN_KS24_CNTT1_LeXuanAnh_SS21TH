package com.example.base_spring_boot.models.services.impl;

import com.example.base_spring_boot.exceptions.HttpBadRequestException;
import com.example.base_spring_boot.exceptions.HttpNotFoundException;
import com.example.base_spring_boot.models.entities.RefreshToken;
import com.example.base_spring_boot.models.entities.User;
import com.example.base_spring_boot.models.repositories.IRefreshTokenRepository;
import com.example.base_spring_boot.models.repositories.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenServiceImpl {
    private final IRefreshTokenRepository refreshTokenRepository;
    private final IUserRepository userRepository;

    public RefreshToken createRefreshToken(User user){
        RefreshToken refreshToken = RefreshToken.builder()
                        .token(UUID.randomUUID().toString())
                        .expiryDate(new Date(System.currentTimeMillis() + 7L * 24 * 60 * 60 * 1000))
                        .revoked(false)
                        .user(user)
                        .build();
        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken createRefreshToken(Long userId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new HttpNotFoundException("User not found"));
        return createRefreshToken(user);
    }

    public Optional<RefreshToken> findByToken(String token){
        return Optional.ofNullable(refreshTokenRepository.findByToken(token));
    }

    public void verifyExpiration(
            RefreshToken token){
        if(token.isRevoked()){
            throw new HttpBadRequestException("Refresh token revoked");
        }
        if(token.getExpiryDate() != null && token.getExpiryDate().before(new Date(System.currentTimeMillis()))){
            refreshTokenRepository.delete(token);
            throw new HttpBadRequestException("Refresh token expired");
        }
    }

    public void revokeToken(String token){
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token);
        if(refreshToken == null){
            throw new HttpNotFoundException("Token not found");
        }
        refreshToken.setRevoked(true);
        refreshTokenRepository.save(refreshToken);
    }

}