package ru.vinterum.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.vinterum.core.entity.MentorCourseAccess;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MentorCourseAccessRepository extends JpaRepository<MentorCourseAccess, UUID> {
    List<MentorCourseAccess> findAllByMentorId(UUID mentorId);
    
    @Query("SELECT mca FROM MentorCourseAccess mca WHERE mca.mentor.id = :mentorId AND mca.courseId = :courseId")
    Optional<MentorCourseAccess> findByMentorIdAndCourseId(@Param("mentorId") UUID mentorId, @Param("courseId") String courseId);
    
    @Query("SELECT DISTINCT mca.courseId FROM MentorCourseAccess mca WHERE mca.mentor.id = :mentorId")
    List<String> findAllCourseIdsByMentorId(@Param("mentorId") UUID mentorId);
}
