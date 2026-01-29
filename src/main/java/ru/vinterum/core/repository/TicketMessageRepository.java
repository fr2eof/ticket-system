package ru.vinterum.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.vinterum.core.entity.TicketMessage;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TicketMessageRepository extends JpaRepository<TicketMessage, UUID> {
    List<TicketMessage> findAllByTicketIdOrderByCreatedAtAsc(UUID ticketId);
    
    List<TicketMessage> findAllByIdIn(List<UUID> ids);
    
    Optional<TicketMessage> findByExternalReference(String externalReference);
}
