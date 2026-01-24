package com.example.securitydemo.Controller;

import com.example.securitydemo.Service.BadgeService;
import com.example.securitydemo.Service.security.CustomUserDetails;
import com.example.securitydemo.model.entity.Badge;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/badges")
public class BadgeController {

    private final BadgeService badgeService;

    public BadgeController(BadgeService badgeService) {
        this.badgeService = badgeService;
    }

    @GetMapping("/get")
    public ResponseEntity<List<Badge>> getBadgesByUser(
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        return ResponseEntity.ok(
                badgeService.getBadgesForUser(userDetails.getUserId())
        );
    }
}

