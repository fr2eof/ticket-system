package ru.vinterum.core.io.controller.dto.metric;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Singular;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class MetricQueryRequest {
    @JsonProperty("metricType")
    String metricType;

    @JsonProperty("filters")
    Map<String, Object> filters;

    @JsonProperty("startDate")
    LocalDateTime startDate;

    @JsonProperty("endDate")
    LocalDateTime endDate;

    @JsonProperty("groupBy")
    @Singular("groupByItem")
    List<String> groupBy;
}
