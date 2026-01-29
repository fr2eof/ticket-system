package ru.vinterum.core.io.controller.dto.integration;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class WebhookConfigRequest {
    @NotBlank(message = "Webhook URL is required")
    @JsonProperty("webhookUrl")
    String webhookUrl;

    @JsonProperty("secretKey")
    String secretKey;
}
