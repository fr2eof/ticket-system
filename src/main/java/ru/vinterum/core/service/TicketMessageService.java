package ru.vinterum.core.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vinterum.core.entity.TicketMessage;
import ru.vinterum.core.exception.MessageNotFoundException;
import ru.vinterum.core.repository.TicketMessageRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketMessageService {
    private final TicketMessageRepository repository;

    @Transactional(readOnly = true)
    public TicketMessage getById(UUID id) {
        return findById(id).orElseThrow(() -> MessageNotFoundException.byId(id));
    }

    @Transactional(readOnly = true)
    public Optional<TicketMessage> findById(UUID id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<TicketMessage> getAllByIds(Collection<UUID> ids) {
        var result = findAllByIds(ids);
        if (result.size() < ids.size()) {
            throw MessageNotFoundException.byId(ids.stream().findFirst().orElseThrow());
        }
        return result;
    }

    @Transactional(readOnly = true)
    public List<TicketMessage> findAllByIds(Collection<UUID> ids) {
        return repository.findAllByIdIn(ids.stream().toList());
    }

    @Transactional(readOnly = true)
    public List<TicketMessage> findAllByTicketId(UUID ticketId) {
        return repository.findAllByTicketIdOrderByCreatedAtAsc(ticketId);
    }

    @Transactional(readOnly = true)
    public Optional<TicketMessage> findByExternalReference(String externalReference) {
        return repository.findByExternalReference(externalReference);
    }

    @Transactional
    public TicketMessage save(TicketMessage message) {
        return repository.save(message);
    }
}
