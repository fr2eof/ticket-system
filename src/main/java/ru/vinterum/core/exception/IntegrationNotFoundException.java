package ru.vinterum.core.exception;

import java.util.Map;
import java.util.UUID;

public final class IntegrationNotFoundException extends NotFoundException {

    public IntegrationNotFoundException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    private static final String BY_ID_MESSAGE = "Integration not found by id '%s'";

    public static IntegrationNotFoundException byId(UUID id) {
        return new IntegrationNotFoundException(
                ErrorCode.INTEGRATION_NOT_FOUND.name(),
                BY_ID_MESSAGE.formatted(id),
                Map.of("id", id.toString())
        );
    }
}
