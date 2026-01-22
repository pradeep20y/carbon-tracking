package com.example.securitydemo.Repo;


import com.example.securitydemo.model.entity.CarbonLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarbonLogRepository extends JpaRepository<CarbonLog, Long> {

    Optional<CarbonLog> findTopByUserIdOrderByCreatedAtDesc(Long userId);
}