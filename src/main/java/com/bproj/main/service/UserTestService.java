package com.bproj.main.service;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.bproj.main.model.User_Test;
import com.bproj.main.repository.UserRepositoryTest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserTestService {

    private final UserRepositoryTest userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public User_Test registerUser(User_Test user) {
        user.setPassword(encoder.encode(user.getPassword()));
        if (user.getRole() == null) user.setRole("ROLE_USER");
        return userRepository.save(user);
    }
}
