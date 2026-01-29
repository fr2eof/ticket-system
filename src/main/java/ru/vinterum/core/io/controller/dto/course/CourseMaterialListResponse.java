package ru.vinterum.core.io.controller.dto.course;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Singular;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class CourseMaterialListResponse {
    @JsonProperty("materials")
    @Singular("material")
    List<CourseMaterialResponse> materials;
}
