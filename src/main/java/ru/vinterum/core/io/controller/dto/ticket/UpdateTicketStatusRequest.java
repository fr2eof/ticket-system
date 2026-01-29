package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;
import ru.vinterum.core.entity.TicketStatus;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class UpdateTicketStatusRequest {
    @NotNull(message = "Status is required")
    @JsonProperty("status")
    TicketStatus status;
}
