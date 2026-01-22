package com.example.securitydemo.Controller;

import com.example.securitydemo.Repo.UserRepository;
import com.example.securitydemo.Service.UserService;

import com.example.securitydemo.dto.SignUpRequest;
import org.springframework.web.bind.annotation.RestController;

import com.example.securitydemo.Service.security.jwt.JwtUtils;
import com.example.securitydemo.dto.LoginRequest;
import com.example.securitydemo.dto.LoginResponse;

import com.example.securitydemo.model.entity.User;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class AuthenticationController {

    @Autowired
    public UserService userService;

    @Autowired
    public UserRepository userRepository;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private AuthenticationManager authenticationManager;

    @GetMapping("ping")
    public String ping() {
        return new String("pong");
    }

    @GetMapping("pong")
    public String pong() {
        return new String("ping");
    }


    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        Authentication authentication;
        try {
            authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),
                            loginRequest.getPassword()));
        } catch (AuthenticationException exception) {
            Map<String, Object> map = new HashMap<>();
            map.put("message", "Bad credentials");
            map.put("status", false);
            return new ResponseEntity<Object>(map, HttpStatus.NOT_FOUND);
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String email = authentication.getName(); // this is the username → your email

        // Load domain user (not Spring Security User)

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found in database"));

        // Generate JWT from email
        String jwtToken = jwtUtils.generateTokenFromUsername(user.getEmail());

        // Build clean API response
        LoginResponse response = new LoginResponse(
                jwtToken,
                user.getEmail(),
                user.getName(),
                user.getRole().name()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/signup")
    public String signup(@RequestBody SignUpRequest userRequest) {
        return userService.signup(userRequest);
    }


}
