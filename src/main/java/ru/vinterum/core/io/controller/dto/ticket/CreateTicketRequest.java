package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;
import ru.vinterum.core.entity.TicketPriority;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class CreateTicketRequest {
    @NotBlank(message = "Subject is required")
    @JsonProperty("subject")
    String subject;

    @JsonProperty("description")
    String description;

    @JsonProperty("priority")
    TicketPriority priority;

    @JsonProperty("externalReference")
    String externalReference;

    @JsonProperty("externalLink")
    String externalLink;
}
