package ru.vinterum.core.exception;

import java.util.Map;

public final class ValidationException extends ApplicationException {

    public ValidationException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    public static ValidationException failed(String field, String reason) {
        return new ValidationException(
                ErrorCode.VALIDATION_FAILED.name(),
                "Validation failed for field '%s': %s".formatted(field, reason),
                Map.of("field", field, "reason", reason)
        );
    }
}
