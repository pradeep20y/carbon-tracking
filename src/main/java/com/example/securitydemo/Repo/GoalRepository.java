package com.example.securitydemo.Repo;


import com.example.securitydemo.enums.Status;
import com.example.securitydemo.model.entity.Goal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
public interface GoalRepository extends JpaRepository<Goal, Long> {

    Optional<Goal> findByUserIdAndStatus(Long userId, Status status);
}