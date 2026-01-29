package ru.vinterum.core.io.controller.dto.message;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class MessageCreateRequest {
    @NotBlank(message = "Message text is required")
    @JsonProperty("message")
    String message;

    @JsonProperty("source")
    @Builder.Default
    String source = "INTERNAL";

    @JsonProperty("externalReference")
    String externalReference;

    @JsonProperty("metadata")
    Map<String, Object> metadata;
}
