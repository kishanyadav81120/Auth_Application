package com.kishan.AuthenticationBackendApplication.Payload;

public record LoginRequest(
        String email,
        String password
) {
}
