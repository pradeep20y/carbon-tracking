package com.example.securitydemo.Service;


import com.example.securitydemo.dto.SignUpRequest;
import com.example.securitydemo.model.entity.User;
import com.example.securitydemo.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    public UserRepository jpaRepo;

    @Autowired
    public PasswordEncoder passwordEncoder;

    public String signup(SignUpRequest UserRequest) {

        User users = new User(UserRequest.getName(), UserRequest.getEmail(), passwordEncoder.encode(UserRequest.getPassword()),UserRequest.getRole());
        users = jpaRepo.save(users);
        return "Registered Successfull";

    }
}
