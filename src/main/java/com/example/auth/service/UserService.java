package com.example.auth.service;

import com.example.auth.domain.User;
import com.example.auth.dto.LoginRequest;
import com.example.auth.dto.SignupRequest;
import com.example.auth.repository.UserRepository;
import com.example.auth.util.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    public User signup(SignupRequest signupRequest) {
        log.info("Signing up user with username: {}", signupRequest.getUsername());
        if (userRepository.findByUsername(signupRequest.getUsername()).isPresent()) {
            log.error("Username {} already exists", signupRequest.getUsername());
            throw new RuntimeException("Username already exists");
        }
        User user = new User();
        user.setUsername(signupRequest.getUsername());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
        user.setEmail(signupRequest.getEmail());
        User savedUser = userRepository.save(user);
        log.info("User {} signed up successfully", savedUser.getUsername());
        return savedUser;
    }

    public String login(LoginRequest loginRequest) {
        log.info("Logging in user with username: {}", loginRequest.getUsername());
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
        );
        String token = jwtTokenProvider.generateToken(authentication.getName());
        log.info("User {} logged in successfully", authentication.getName());
        return token;
    }

    public void forgotPassword(String email) {
        log.info("Processing forgot password request for email: {}", email);
        userRepository.findByEmail(email).ifPresentOrElse(user -> {
            String newPassword = java.util.UUID.randomUUID().toString();
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
            log.info("New password generated for user {}", user.getUsername());
            // In a real application, you would send an email with the new password
            System.out.println("New password for user " + user.getUsername() + " is " + newPassword);
        }, () -> log.warn("Forgot password request for non-existent email: {}", email));
    }
}
