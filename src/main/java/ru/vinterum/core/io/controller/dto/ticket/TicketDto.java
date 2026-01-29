package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;
import ru.vinterum.core.entity.TicketPriority;
import ru.vinterum.core.entity.TicketStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class TicketDto {
    @JsonProperty("id")
    UUID id;

    @JsonProperty("subject")
    String subject;

    @JsonProperty("description")
    String description;

    @JsonProperty("status")
    TicketStatus status;

    @JsonProperty("createdById")
    UUID createdById;

    @JsonProperty("assignedMentorId")
    UUID assignedMentorId;

    @JsonProperty("priority")
    TicketPriority priority;

    @JsonProperty("externalReference")
    String externalReference;

    @JsonProperty("externalLink")
    String externalLink;

    @JsonProperty("createdAt")
    LocalDateTime createdAt;

    @JsonProperty("updatedAt")
    LocalDateTime updatedAt;
}
