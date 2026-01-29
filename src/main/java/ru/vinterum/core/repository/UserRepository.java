package ru.vinterum.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vinterum.core.entity.Role;
import ru.vinterum.core.entity.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
    
    List<User> findAllByRole(Role role);
    
    List<User> findAllByIdIn(List<UUID> ids);
}
