package ru.vinterum.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.vinterum.core.entity.Ticket;
import ru.vinterum.core.entity.TicketStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, UUID> {
    List<Ticket> findAllByStatus(TicketStatus status);
    
    List<Ticket> findAllByAssignedMentorId(UUID mentorId);
    
    List<Ticket> findAllByCreatedById(UUID createdById);
    
    @Query("SELECT t FROM Ticket t WHERE t.assignedMentor.id = :mentorId AND t.status = :status")
    List<Ticket> findAllByAssignedMentorIdAndStatus(@Param("mentorId") UUID mentorId, @Param("status") TicketStatus status);
    
    List<Ticket> findAllByIdIn(List<UUID> ids);
    
    Optional<Ticket> findByExternalReference(String externalReference);
}
