package ru.vinterum.core.io.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.vinterum.core.config.security.JwtTokenProvider;
import ru.vinterum.core.service.AuthService;
import ru.vinterum.core.io.controller.dto.auth.LoginRequest;
import ru.vinterum.core.io.controller.dto.auth.LoginResponse;
import ru.vinterum.core.io.controller.dto.auth.RefreshTokenRequest;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtTokenProvider tokenProvider;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        var user = authService.authenticate(request.getEmail(), request.getPassword());
        
        String accessToken = tokenProvider.generateAccessToken(
                user.getId(),
                user.getEmail(),
                user.getRole().name()
        );
        String refreshToken = tokenProvider.generateRefreshToken(user.getId());

        return ResponseEntity.ok(LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build());
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        if (!tokenProvider.validateToken(request.getRefreshToken()) || 
            !tokenProvider.isRefreshToken(request.getRefreshToken())) {
            return ResponseEntity.status(401).build();
        }

        var userId = tokenProvider.getUserId(request.getRefreshToken());
        var user = authService.getUserById(userId);

        String accessToken = tokenProvider.generateAccessToken(
                user.getId(),
                user.getEmail(),
                user.getRole().name()
        );
        String refreshToken = tokenProvider.generateRefreshToken(user.getId());

        return ResponseEntity.ok(LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build());
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout() {
        // В stateless архитектуре logout обычно обрабатывается на клиенте
        // Здесь можно добавить логику инвалидации токенов, если используется blacklist
        return ResponseEntity.ok().build();
    }
}
