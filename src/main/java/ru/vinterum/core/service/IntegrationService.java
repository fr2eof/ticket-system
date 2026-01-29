package ru.vinterum.core.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vinterum.core.entity.Integration;
import ru.vinterum.core.exception.IntegrationNotFoundException;
import ru.vinterum.core.repository.IntegrationRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IntegrationService {
    private final IntegrationRepository repository;

    @Transactional(readOnly = true)
    public Integration getById(UUID id) {
        return findById(id).orElseThrow(() -> IntegrationNotFoundException.byId(id));
    }

    @Transactional(readOnly = true)
    public Optional<Integration> findById(UUID id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Integration> findByName(String name) {
        return repository.findByName(name);
    }

    @Transactional(readOnly = true)
    public List<Integration> getAllByIds(Collection<UUID> ids) {
        var result = findAllByIds(ids);
        if (result.size() < ids.size()) {
            throw IntegrationNotFoundException.byId(ids.stream().findFirst().orElseThrow());
        }
        return result;
    }

    @Transactional(readOnly = true)
    public List<Integration> findAllByIds(Collection<UUID> ids) {
        return repository.findAllByIdIn(ids.stream().toList());
    }

    @Transactional(readOnly = true)
    public List<Integration> findAllActive() {
        return repository.findAllByIsActiveTrue();
    }

    @Transactional
    public Integration save(Integration integration) {
        return repository.save(integration);
    }
}
