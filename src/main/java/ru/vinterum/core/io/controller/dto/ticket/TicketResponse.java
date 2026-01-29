package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;
import java.util.UUID;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class TicketResponse {
    @JsonProperty("id")
    UUID id;

    @JsonProperty("subject")
    String subject;

    @JsonProperty("description")
    String description;

    @JsonProperty("status")
    String status;

    @JsonProperty("priority")
    String priority;

    @JsonProperty("createdById")
    UUID createdById;

    @JsonProperty("assignedMentorId")
    UUID assignedMentorId;

    @JsonProperty("externalReference")
    String externalReference;

    @JsonProperty("externalLink")
    String externalLink;

    @JsonProperty("createdAt")
    LocalDateTime createdAt;

    @JsonProperty("updatedAt")
    LocalDateTime updatedAt;
}
