package com.example.securitydemo.Service;

import com.example.securitydemo.Repo.BadgeRepository;
import com.example.securitydemo.model.entity.Badge;
import com.example.securitydemo.model.entity.Goal;
import com.example.securitydemo.model.event.GoalCompletedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BadgeService {
    BadgeRepository badgeRepository;
    public BadgeService(BadgeRepository badgeRepository) {
        this.badgeRepository = badgeRepository;
    }

    @Transactional
    @EventListener
    public void unlockGoalCompletionBadge(GoalCompletedEvent event) {

        String badgeName = "GOAL_COMPLETED_" + event.getGoalId();
        // Idempotent proof.
        if (badgeRepository.existsByUserIdAndBadgeName(
                event.getUserId(), badgeName)) {
            return;
        }

        Badge badge = new Badge();
        badge.setUserId(event.getUserId());
        badge.setBadgeName(badgeName);
        badge.setDescription("Completed goal: " + event.getGoalDescription());

        badgeRepository.save(badge);
    }

    @Transactional(readOnly = true)
    public List<Badge> getBadgesForUser(Long userId) {
        return badgeRepository.findByUserId(userId);
    }
}
