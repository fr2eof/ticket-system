package ru.vinterum.core.io.controller.dto.metric;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.Map;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class MetricResponse {
    @JsonProperty("metricType")
    String metricType;

    @JsonProperty("value")
    Object value;

    @JsonProperty("data")
    Map<String, Object> data;

    @JsonProperty("computedAt")
    java.time.LocalDateTime computedAt;
}
