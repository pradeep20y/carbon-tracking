package com.example.securitydemo.Controller;


import com.example.securitydemo.Service.GoalService;
import com.example.securitydemo.Service.security.CustomUserDetails;
import com.example.securitydemo.dto.GoalProgressResponse;
import com.example.securitydemo.dto.GoalRequest;
import com.example.securitydemo.model.entity.Goal;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/goals")
public class GoalController {

    private final GoalService goalService;

    public GoalController(GoalService goalService) {
        this.goalService = goalService;
    }

    // User sets a goal
    @PostMapping
    public ResponseEntity<Goal> createGoal(
           @RequestBody GoalRequest goalRequest,
           @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        Goal goal = goalService.createGoal(userDetails.getUserId(),goalRequest);
        return ResponseEntity.ok(goal);
    }

    @GetMapping("/goal/progress")
    public ResponseEntity<GoalProgressResponse> getGoalProgress(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(goalService.getGoalProgress(userDetails.getUserId()));
    }
}
