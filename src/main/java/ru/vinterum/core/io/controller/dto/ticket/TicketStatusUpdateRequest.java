package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class TicketStatusUpdateRequest {
    @NotBlank(message = "Status is required")
    @JsonProperty("status")
    String status;
}
