package com.vitor.backend.dto;

public record LoginRequest(
        String username,
        String password
) {
}