package ru.vinterum.core.exception;

import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

public final class TicketNotFoundException extends NotFoundException {

    public TicketNotFoundException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    private static final String BY_ID_MESSAGE = "Ticket not found by id '%s'";
    private static final String BY_IDS_MESSAGE = "Tickets not found by ids: %s";

    public static TicketNotFoundException byId(UUID id) {
        return new TicketNotFoundException(
                ErrorCode.TICKET_NOT_FOUND.name(),
                BY_ID_MESSAGE.formatted(id),
                Map.of("id", id.toString())
        );
    }

    public static TicketNotFoundException byIds(Collection<UUID> ids) {
        return new TicketNotFoundException(
                ErrorCode.TICKET_NOT_FOUND.name(),
                BY_IDS_MESSAGE.formatted(ids),
                Map.of("ids", ids.stream().map(UUID::toString).collect(Collectors.joining(", ")))
        );
    }
}
