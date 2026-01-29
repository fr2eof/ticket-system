package ru.vinterum.core.exception;

import java.util.Map;
import ru.vinterum.core.entity.TicketStatus;

public final class TicketStatusTransitionException extends ApplicationException {

    public TicketStatusTransitionException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    public static TicketStatusTransitionException invalidTransition(TicketStatus from, TicketStatus to) {
        return new TicketStatusTransitionException(
                ErrorCode.TICKET_INVALID_STATUS_TRANSITION.name(),
                "Invalid status transition from '%s' to '%s'".formatted(from, to),
                Map.of("from", from.name(), "to", to.name())
        );
    }
}
