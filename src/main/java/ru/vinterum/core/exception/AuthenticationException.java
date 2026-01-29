package ru.vinterum.core.exception;

import java.util.Map;

public final class AuthenticationException extends ApplicationException {

    public AuthenticationException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    public static AuthenticationException failed(String reason) {
        return new AuthenticationException(
                ErrorCode.AUTHENTICATION_FAILED.name(),
                "Authentication failed: " + reason,
                Map.of("reason", reason)
        );
    }

    public static AuthenticationException invalidToken() {
        return new AuthenticationException(
                ErrorCode.INVALID_TOKEN.name(),
                "Invalid token",
                Map.of()
        );
    }

    public static AuthenticationException tokenExpired() {
        return new AuthenticationException(
                ErrorCode.TOKEN_EXPIRED.name(),
                "Token expired",
                Map.of()
        );
    }
}
