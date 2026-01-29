package ru.vinterum.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vinterum.core.entity.Integration;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IntegrationRepository extends JpaRepository<Integration, UUID> {
    Optional<Integration> findByName(String name);
    
    List<Integration> findAllByIsActiveTrue();
    
    List<Integration> findAllByIdIn(List<UUID> ids);
}
