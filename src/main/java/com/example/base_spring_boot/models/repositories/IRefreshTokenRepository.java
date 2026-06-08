package com.example.base_spring_boot.models.repositories;


import com.example.base_spring_boot.models.entities.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    RefreshToken findByToken(String token);
}
