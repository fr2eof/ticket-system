package ru.vinterum.core.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vinterum.core.entity.CourseMaterial;
import ru.vinterum.core.entity.MaterialType;
import ru.vinterum.core.exception.CourseMaterialNotFoundException;
import ru.vinterum.core.repository.CourseMaterialRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseMaterialService {
    private final CourseMaterialRepository repository;

    @Transactional(readOnly = true)
    public CourseMaterial getById(UUID id) {
        return findById(id).orElseThrow(() -> CourseMaterialNotFoundException.byId(id));
    }

    @Transactional(readOnly = true)
    public java.util.Optional<CourseMaterial> findById(UUID id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<CourseMaterial> getAllByIds(Collection<UUID> ids) {
        var result = findAllByIds(ids);
        if (result.size() < ids.size()) {
            throw CourseMaterialNotFoundException.byId(ids.stream().findFirst().orElseThrow());
        }
        return result;
    }

    @Transactional(readOnly = true)
    public List<CourseMaterial> findAllByIds(Collection<UUID> ids) {
        return repository.findAllByIdIn(ids.stream().toList());
    }

    @Transactional(readOnly = true)
    public List<CourseMaterial> findAllByCourseId(String courseId) {
        return repository.findAllByCourseId(courseId);
    }

    @Transactional(readOnly = true)
    public List<CourseMaterial> findAllByType(MaterialType type) {
        return repository.findAllByType(type);
    }

    @Transactional(readOnly = true)
    public List<CourseMaterial> findAllByCourseIdAndType(String courseId, MaterialType type) {
        return repository.findAllByCourseIdAndType(courseId, type);
    }

    @Transactional
    public CourseMaterial save(CourseMaterial material) {
        return repository.save(material);
    }
}
