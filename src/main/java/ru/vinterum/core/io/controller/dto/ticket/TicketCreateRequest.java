package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class TicketCreateRequest {
    @NotBlank(message = "Subject is required")
    @JsonProperty("subject")
    String subject;

    @JsonProperty("description")
    String description;

    @JsonProperty("priority")
    String priority;

    @JsonProperty("externalReference")
    String externalReference;

    @JsonProperty("externalLink")
    String externalLink;
}
