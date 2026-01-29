package ru.vinterum.core.exception;

import java.util.Map;

public final class AccessDeniedException extends ApplicationException {

    public AccessDeniedException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    public static AccessDeniedException forResource(String resource, String action) {
        return new AccessDeniedException(
                ErrorCode.ACCESS_DENIED.name(),
                "Access denied for resource '%s' with action '%s'".formatted(resource, action),
                Map.of("resource", resource, "action", action)
        );
    }
}
