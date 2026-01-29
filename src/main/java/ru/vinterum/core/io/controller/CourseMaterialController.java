package ru.vinterum.core.io.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.vinterum.core.entity.CourseMaterial;
import ru.vinterum.core.entity.MaterialType;
import ru.vinterum.core.entity.Role;
import ru.vinterum.core.entity.User;
import ru.vinterum.core.service.CourseMaterialService;
import ru.vinterum.core.service.MentorCourseAccessService;
import ru.vinterum.core.service.UserService;
import ru.vinterum.core.io.controller.dto.course.CourseMaterialListResponse;
import ru.vinterum.core.io.controller.dto.course.CourseMaterialResponse;
import ru.vinterum.core.io.controller.mapper.CourseMaterialMapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api/v1/courses/materials")
@RequiredArgsConstructor
public class CourseMaterialController {

    private final CourseMaterialService materialService;
    private final MentorCourseAccessService accessService;
    private final UserService userService;
    private final CourseMaterialMapper materialMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR')")
    public ResponseEntity<CourseMaterialListResponse> getMaterials(
            @RequestParam(required = false) String courseId,
            @RequestParam(required = false) String type,
            Authentication authentication) {
        
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User currentUser = userService.getById(currentUserId);
        
        List<CourseMaterial> materials;
        
        if (currentUser.getRole() == Role.ADMIN) {
            // Админ видит все материалы
            if (courseId != null && type != null) {
                materials = materialService.findAllByCourseIdAndType(courseId, MaterialType.valueOf(type));
            } else if (courseId != null) {
                materials = materialService.findAllByCourseId(courseId);
            } else if (type != null) {
                materials = materialService.findAllByType(MaterialType.valueOf(type));
            } else {
                materials = List.of(); // В реальности нужен метод findAll
            }
        } else {
            // Ментор видит только материалы по курсам, к которым у него есть доступ
            List<String> accessibleCourseIds = accessService.findAllCourseIdsByMentorId(currentUserId);
            
            Stream<CourseMaterial> materialStream = accessibleCourseIds.stream()
                    .flatMap(cid -> materialService.findAllByCourseId(cid).stream());
            
            if (courseId != null) {
                materialStream = materialStream.filter(m -> m.getCourseId().equals(courseId));
            }
            if (type != null) {
                MaterialType materialType = MaterialType.valueOf(type);
                materialStream = materialStream.filter(m -> m.getType() == materialType);
            }
            
            materials = materialStream.collect(Collectors.toList());
        }
        
        List<CourseMaterialResponse> responses = materials.stream()
                .map(materialMapper::toResponse)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(CourseMaterialListResponse.builder()
                .materials(responses)
                .build());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR')")
    public ResponseEntity<CourseMaterialResponse> getMaterial(
            @PathVariable UUID id,
            Authentication authentication) {
        
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User currentUser = userService.getById(currentUserId);
        var material = materialService.getById(id);
        
        // Проверка доступа для ментора
        if (currentUser.getRole() == Role.MENTOR) {
            List<String> accessibleCourseIds = accessService.findAllCourseIdsByMentorId(currentUserId);
            if (material.getCourseId() == null || !accessibleCourseIds.contains(material.getCourseId())) {
                return ResponseEntity.status(403).build();
            }
        }
        
        return ResponseEntity.ok(materialMapper.toResponse(material));
    }
}
