package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;
import ru.vinterum.core.entity.MessageSource;

import java.util.Map;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class CreateTicketMessageRequest {
    @NotBlank(message = "Message is required")
    @JsonProperty("message")
    String message;

    @JsonProperty("source")
    @Builder.Default
    MessageSource source = MessageSource.INTERNAL;

    @JsonProperty("externalReference")
    String externalReference;

    @JsonProperty("metadata")
    Map<String, Object> metadata;
}
