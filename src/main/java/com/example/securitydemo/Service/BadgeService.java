package com.example.securitydemo.Service;

import com.example.securitydemo.Repo.BadgeRepository;
import com.example.securitydemo.model.entity.Badge;
import com.example.securitydemo.model.entity.Goal;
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
    public void unlockGoalCompletionBadge(Goal goal) {

        String badgeName = "GOAL_COMPLETED_" + goal.getId();
        // Idempotent proof.
        if (badgeRepository.existsByUserIdAndBadgeName(
                goal.getUserId(), badgeName)) {
            return;
        }

        Badge badge = new Badge();
        badge.setUserId(goal.getUserId());
        badge.setBadgeName(badgeName);
        badge.setDescription("Completed goal: " + goal.getGoalTitle());

        badgeRepository.save(badge);
    }

    @Transactional(readOnly = true)
    public List<Badge> getBadgesForUser(Long userId) {
        return badgeRepository.findByUserId(userId);
    }
}
