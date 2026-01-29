package ru.vinterum.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.vinterum.core.entity.CourseMaterial;
import ru.vinterum.core.entity.MaterialType;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CourseMaterialRepository extends JpaRepository<CourseMaterial, UUID> {
    List<CourseMaterial> findAllByCourseId(String courseId);
    
    List<CourseMaterial> findAllByType(MaterialType type);
    
    @Query("SELECT cm FROM CourseMaterial cm WHERE cm.courseId = :courseId AND cm.type = :type")
    List<CourseMaterial> findAllByCourseIdAndType(@Param("courseId") String courseId, @Param("type") MaterialType type);
    
    List<CourseMaterial> findAllByIdIn(List<UUID> ids);
}
