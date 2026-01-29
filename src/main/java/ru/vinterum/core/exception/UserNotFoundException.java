package ru.vinterum.core.exception;

import java.util.Map;
import java.util.UUID;

public final class UserNotFoundException extends NotFoundException {

    public UserNotFoundException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    private static final String BY_ID_MESSAGE = "User not found by id '%s'";
    private static final String BY_EMAIL_MESSAGE = "User not found by email '%s'";

    public static UserNotFoundException byId(UUID id) {
        return new UserNotFoundException(
                ErrorCode.USER_NOT_FOUND.name(),
                BY_ID_MESSAGE.formatted(id),
                Map.of("id", id.toString())
        );
    }

    public static UserNotFoundException byEmail(String email) {
        return new UserNotFoundException(
                ErrorCode.USER_NOT_FOUND.name(),
                BY_EMAIL_MESSAGE.formatted(email),
                Map.of("email", email)
        );
    }
}
