package com.aerenarslanoglu.eventsapi.user.service;

import com.aerenarslanoglu.eventsapi.user.dto.AuthResponse;
import com.aerenarslanoglu.eventsapi.user.dto.LoginRequest;
import com.aerenarslanoglu.eventsapi.user.dto.RegisterRequest;
import com.aerenarslanoglu.eventsapi.user.entity.Role;
import com.aerenarslanoglu.eventsapi.user.entity.User;
import com.aerenarslanoglu.eventsapi.user.repository.UserRepository;
import com.aerenarslanoglu.eventsapi.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        var user = User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .role(request.role() != null ? request.role() : Role.USER)
                .build();
        userRepository.save(user);
        var jwtToken = jwtUtil.generateToken(user);
        return new AuthResponse(jwtToken);
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );
        var user = userRepository.findByUsername(request.username())
                .orElseThrow();
        var jwtToken = jwtUtil.generateToken(user);
        return new AuthResponse(jwtToken);
    }
}
