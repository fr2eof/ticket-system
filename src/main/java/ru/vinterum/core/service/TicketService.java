package ru.vinterum.core.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vinterum.core.entity.Ticket;
import ru.vinterum.core.entity.TicketStatus;
import ru.vinterum.core.exception.TicketNotFoundException;
import ru.vinterum.core.exception.TicketStatusTransitionException;
import ru.vinterum.core.repository.TicketRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository repository;

    @Transactional(readOnly = true)
    public Ticket getById(UUID id) {
        return findById(id).orElseThrow(() -> TicketNotFoundException.byId(id));
    }

    @Transactional(readOnly = true)
    public Optional<Ticket> findById(UUID id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Ticket> getAllByIds(Collection<UUID> ids) {
        var result = findAllByIds(ids);
        if (result.size() < ids.size()) {
            throw TicketNotFoundException.byIds(ids);
        }
        return result;
    }

    @Transactional(readOnly = true)
    public List<Ticket> findAllByIds(Collection<UUID> ids) {
        return repository.findAllByIdIn(ids.stream().toList());
    }

    @Transactional(readOnly = true)
    public List<Ticket> findAllByStatus(TicketStatus status) {
        return repository.findAllByStatus(status);
    }

    @Transactional(readOnly = true)
    public List<Ticket> findAllByAssignedMentorId(UUID mentorId) {
        return repository.findAllByAssignedMentorId(mentorId);
    }

    @Transactional(readOnly = true)
    public List<Ticket> findAllByAssignedMentorIdAndStatus(UUID mentorId, TicketStatus status) {
        return repository.findAllByAssignedMentorIdAndStatus(mentorId, status);
    }

    @Transactional(readOnly = true)
    public List<Ticket> findAllByCreatedById(UUID createdById) {
        return repository.findAllByCreatedById(createdById);
    }

    @Transactional(readOnly = true)
    public Optional<Ticket> findByExternalReference(String externalReference) {
        return repository.findByExternalReference(externalReference);
    }

    @Transactional
    public Ticket save(Ticket ticket) {
        return repository.save(ticket);
    }

    @Transactional
    public Ticket updateStatus(Ticket ticket, TicketStatus newStatus) {
        TicketStatus currentStatus = ticket.getStatus();
        if (!isValidStatusTransition(currentStatus, newStatus)) {
            throw TicketStatusTransitionException.invalidTransition(currentStatus, newStatus);
        }
        ticket.setStatus(newStatus);
        return repository.save(ticket);
    }

    private boolean isValidStatusTransition(TicketStatus from, TicketStatus to) {
        return switch (from) {
            case NEW -> to == TicketStatus.IN_PROGRESS || to == TicketStatus.CLOSED;
            case IN_PROGRESS -> to == TicketStatus.WAITING_USER || to == TicketStatus.RESOLVED || to == TicketStatus.CLOSED;
            case WAITING_USER -> to == TicketStatus.IN_PROGRESS || to == TicketStatus.RESOLVED || to == TicketStatus.CLOSED;
            case RESOLVED -> to == TicketStatus.CLOSED;
            case CLOSED -> false; // Closed tickets cannot be reopened
        };
    }
}
