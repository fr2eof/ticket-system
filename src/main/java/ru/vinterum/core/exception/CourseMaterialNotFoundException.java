package ru.vinterum.core.exception;

import java.util.Map;
import java.util.UUID;

public final class CourseMaterialNotFoundException extends NotFoundException {

    public CourseMaterialNotFoundException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }

    private static final String BY_ID_MESSAGE = "Course material not found by id '%s'";

    public static CourseMaterialNotFoundException byId(UUID id) {
        return new CourseMaterialNotFoundException(
                ErrorCode.COURSE_MATERIAL_NOT_FOUND.name(),
                BY_ID_MESSAGE.formatted(id),
                Map.of("id", id.toString())
        );
    }
}
