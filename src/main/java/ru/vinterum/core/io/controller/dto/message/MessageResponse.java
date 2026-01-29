package ru.vinterum.core.io.controller.dto.message;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class MessageResponse {
    @JsonProperty("id")
    UUID id;

    @JsonProperty("ticketId")
    UUID ticketId;

    @JsonProperty("message")
    String message;

    @JsonProperty("authorId")
    UUID authorId;

    @JsonProperty("source")
    String source;

    @JsonProperty("externalReference")
    String externalReference;

    @JsonProperty("metadata")
    Map<String, Object> metadata;

    @JsonProperty("createdAt")
    LocalDateTime createdAt;
}
