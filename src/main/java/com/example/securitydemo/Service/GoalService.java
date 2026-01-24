package com.example.securitydemo.Service;

import com.example.securitydemo.Repo.BadgeRepository;
import com.example.securitydemo.Repo.GoalRepository;
import com.example.securitydemo.Service.carbon.CarbonLogService;
import com.example.securitydemo.dto.GoalProgressResponse;
import com.example.securitydemo.dto.GoalRequest;
import com.example.securitydemo.enums.Status;
import com.example.securitydemo.model.entity.Badge;
import com.example.securitydemo.model.entity.Goal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

@Service
public class GoalService {

    private final GoalRepository goalRepository;
    private final CarbonLogService carbonLogService;
    private final BadgeRepository badgeRepository;
    private final BadgeService badgeService;

    public GoalService(GoalRepository goalRepository,
                       CarbonLogService carbonLogService,
                       BadgeRepository badgeRepository,
                       BadgeService badgeService) {
        this.goalRepository = goalRepository;
        this.carbonLogService = carbonLogService;
        this.badgeRepository = badgeRepository;
        this.badgeService = badgeService;
    }

    @Transactional
    public Goal createGoal(Long userId, GoalRequest goalRequest) {

        Double baseline = carbonLogService.getLatestTotalCO2(userId);
        if (baseline == null) {
            throw new IllegalStateException(
                    "Carbon data required before setting a goal"
            );
        }

        goalRepository.findByUserIdAndStatus(userId, Status.ACTIVE)
                .ifPresent(goalRepository::delete);

        Goal goal = new Goal();
// mandatory identifiers
        goal.setUserId(userId);
        goal.setGoalTitle(goalRequest.getGoalTitle());

// emissions
        goal.setInitialEmission(baseline);
        goal.setCurrentEmission(baseline);
        goal.setTargetEmission(goalRequest.getTargetEmission());

// lifecycle
        goal.setStatus(Status.ACTIVE);

        return goalRepository.save(goal);
    }

    @Transactional
    public void updateOnCarbonUpdate(Long userId, Double latestEmission) {

        goalRepository.findByUserIdAndStatus(userId, Status.ACTIVE)
                .ifPresent(goal -> {

                    goal.setCurrentEmission(latestEmission);

                    if (latestEmission <= goal.getTargetEmission()) {
                        goal.setStatus(Status.COMPLETED);
                        // badge logic
                        badgeService.unlockGoalCompletionBadge(goal);

                    }

                    //goalRepository.save(goal);
                });
    }


    @Transactional(readOnly = true)
    public GoalProgressResponse getGoalProgress(Long userId) {

        Goal goal = goalRepository.findByUserIdAndStatus(userId, Status.ACTIVE)
                .orElseThrow(() -> new IllegalStateException("No active goal"));

        double initial = goal.getInitialEmission();
        double current = goal.getCurrentEmission();
        double target = goal.getTargetEmission();

        double progress = (initial - current) / (initial - target);

        // Clamp between 0 and 1 (important)
        progress = Math.max(0, Math.min(1, progress));

        return new GoalProgressResponse(
                goal.getGoalTitle(),
                initial,
                current,
                target,
                progress * 100 // percentage
        );
    }
}
