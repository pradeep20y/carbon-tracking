package com.example.securitydemo.Repo;

import com.example.securitydemo.model.entity.Badge;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BadgeRepository extends JpaRepository<Badge,Long> {
    boolean existsByUserIdAndBadgeName(Long userId, String badgeName);

    List<Badge> findByUserId(Long userId);
}
