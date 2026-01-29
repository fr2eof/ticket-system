package ru.vinterum.core.exception;

import java.util.Map;
import java.util.UUID;

public final class MessageNotFoundException extends NotFoundException {

    public MessageNotFoundException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    private static final String BY_ID_MESSAGE = "Message not found by id '%s'";

    public static MessageNotFoundException byId(UUID id) {
        return new MessageNotFoundException(
                ErrorCode.MESSAGE_NOT_FOUND.name(),
                BY_ID_MESSAGE.formatted(id),
                Map.of("id", id.toString())
        );
    }
}
