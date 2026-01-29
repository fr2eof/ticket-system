package ru.vinterum.core.io.controller.mapper;

import org.springframework.stereotype.Component;
import ru.vinterum.core.entity.CourseMaterial;
import ru.vinterum.core.entity.MaterialType;
import ru.vinterum.core.io.controller.dto.course.CourseMaterialResponse;

@Component
public class CourseMaterialMapper {

    public CourseMaterialResponse toResponse(CourseMaterial material) {
        if (material == null) {
            return null;
        }
        return CourseMaterialResponse.builder()
                .id(material.getId())
                .title(material.getTitle())
                .description(material.getDescription())
                .type(material.getType() != null ? material.getType().name() : null)
                .courseId(material.getCourseId())
                .resourceUrl(material.getResourceUrl())
                .createdAt(material.getCreatedAt())
                .updatedAt(material.getUpdatedAt())
                .build();
    }

    public MaterialType toMaterialType(String type) {
        if (type == null) {
            return null;
        }
        try {
            return MaterialType.valueOf(type);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
