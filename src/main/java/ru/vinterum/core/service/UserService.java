package ru.vinterum.core.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vinterum.core.entity.Role;
import ru.vinterum.core.entity.User;
import ru.vinterum.core.exception.UserNotFoundException;
import ru.vinterum.core.repository.UserRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;

    @Transactional(readOnly = true)
    public User getById(UUID id) {
        return findById(id).orElseThrow(() -> UserNotFoundException.byId(id));
    }

    @Transactional(readOnly = true)
    public Optional<User> findById(UUID id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Transactional(readOnly = true)
    public User getByEmail(String email) {
        return findByEmail(email).orElseThrow(() -> UserNotFoundException.byEmail(email));
    }

    @Transactional(readOnly = true)
    public List<User> getAllByIds(Collection<UUID> ids) {
        var result = findAllByIds(ids);
        if (result.size() < ids.size()) {
            throw UserNotFoundException.byId(ids.stream().findFirst().orElseThrow());
        }
        return result;
    }

    @Transactional(readOnly = true)
    public List<User> findAllByIds(Collection<UUID> ids) {
        return repository.findAllByIdIn(ids.stream().toList());
    }

    @Transactional(readOnly = true)
    public List<User> findAllByRole(Role role) {
        return repository.findAllByRole(role);
    }

    @Transactional
    public User save(User user) {
        return repository.save(user);
    }
}
