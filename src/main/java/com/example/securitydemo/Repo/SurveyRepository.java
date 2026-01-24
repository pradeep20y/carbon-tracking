package com.example.securitydemo.Repo;

import com.example.securitydemo.model.entity.Survey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SurveyRepository extends JpaRepository<Survey, Long> {
    Optional<Survey> findByIdAndUserId(Long id, Long userId);
    Optional<Survey> findById(Long id);
    List<Survey> findAllByUserId(Long userId);
}
