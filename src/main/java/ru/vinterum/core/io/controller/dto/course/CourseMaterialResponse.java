package ru.vinterum.core.io.controller.dto.course;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;
import java.util.UUID;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class CourseMaterialResponse {
    @JsonProperty("id")
    UUID id;

    @JsonProperty("title")
    String title;

    @JsonProperty("description")
    String description;

    @JsonProperty("type")
    String type;

    @JsonProperty("courseId")
    String courseId;

    @JsonProperty("resourceUrl")
    String resourceUrl;

    @JsonProperty("createdAt")
    LocalDateTime createdAt;

    @JsonProperty("updatedAt")
    LocalDateTime updatedAt;
}
