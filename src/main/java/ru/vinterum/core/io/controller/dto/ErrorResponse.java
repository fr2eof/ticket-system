package ru.vinterum.core.io.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class ErrorResponse {
    @JsonProperty("code")
    String code;

    @JsonProperty("message")
    String message;

    @JsonProperty("traceId")
    String traceId;

    @JsonProperty("params")
    Map<String, String> params;
}
