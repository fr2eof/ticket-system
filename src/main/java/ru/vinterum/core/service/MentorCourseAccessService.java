package ru.vinterum.core.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vinterum.core.entity.MentorCourseAccess;
import ru.vinterum.core.repository.MentorCourseAccessRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MentorCourseAccessService {
    private final MentorCourseAccessRepository repository;

    @Transactional(readOnly = true)
    public List<MentorCourseAccess> findAllByMentorId(UUID mentorId) {
        return repository.findAllByMentorId(mentorId);
    }

    @Transactional(readOnly = true)
    public Optional<MentorCourseAccess> findByMentorIdAndCourseId(UUID mentorId, String courseId) {
        return repository.findByMentorIdAndCourseId(mentorId, courseId);
    }

    @Transactional(readOnly = true)
    public List<String> findAllCourseIdsByMentorId(UUID mentorId) {
        return repository.findAllCourseIdsByMentorId(mentorId);
    }

    @Transactional
    public MentorCourseAccess save(MentorCourseAccess access) {
        return repository.save(access);
    }

    @Transactional
    public void delete(MentorCourseAccess access) {
        repository.delete(access);
    }
}
