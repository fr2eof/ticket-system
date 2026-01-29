package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;
import ru.vinterum.core.entity.MessageSource;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class TicketMessageDto {
    @JsonProperty("id")
    UUID id;

    @JsonProperty("ticketId")
    UUID ticketId;

    @JsonProperty("message")
    String message;

    @JsonProperty("authorId")
    UUID authorId;

    @JsonProperty("source")
    MessageSource source;

    @JsonProperty("externalReference")
    String externalReference;

    @JsonProperty("metadata")
    Map<String, Object> metadata;

    @JsonProperty("createdAt")
    LocalDateTime createdAt;
}
