package com.vitor.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vitor.backend.dto.LoginRequest;
import com.vitor.backend.entity.User;
import com.vitor.backend.repository.UserRepository;
import com.vitor.backend.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public String login(LoginRequest request) {

        User user = repository.findByUsername(request.username())
                .orElseThrow();

        boolean passwordOk = encoder.matches(
                request.password(),
                user.getPassword()
        );

        if (!passwordOk) {
            throw new RuntimeException("Senha inválida");
        }

        return jwtService.generateToken(user.getUsername());
    }
}