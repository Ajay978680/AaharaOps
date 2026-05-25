package com.aharamOps.aaharaops_backend.services;

import com.aharamOps.aaharaops_backend.controller.CreateAdminRequest;
import com.aharamOps.aaharaops_backend.dto.LoginRequest;
import com.aharamOps.aaharaops_backend.dto.RegisterRequest;
import com.aharamOps.aaharaops_backend.entity.User;
import com.aharamOps.aaharaops_backend.entity.Role;
import com.aharamOps.aaharaops_backend.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.aharamOps.aaharaops_backend.util.JwtUtil;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }
        User newUser = new User();
        newUser.setName(request.getName());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
        newUser.setRole(Role.STAFF);
        userRepository.save(newUser);

        return "User registered successfully";
    }

    public String createAdmin(
            CreateAdminRequest request) {

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        user.setRole(Role.ADMIN);

        userRepository.save(user);

        return "Admin Created Successfully";
    }

    public String login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        boolean isPasswordCorrect = passwordEncoder.matches(
                request.getPassword(), user.getPassword());

        if (!isPasswordCorrect) {
            throw new RuntimeException("Password Incorrect!");
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}
