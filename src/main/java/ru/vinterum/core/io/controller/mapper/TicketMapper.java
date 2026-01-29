package ru.vinterum.core.io.controller.mapper;

import org.springframework.stereotype.Component;
import ru.vinterum.core.entity.Ticket;
import ru.vinterum.core.entity.TicketPriority;
import ru.vinterum.core.entity.TicketStatus;
import ru.vinterum.core.io.controller.dto.ticket.TicketCreateRequest;
import ru.vinterum.core.io.controller.dto.ticket.TicketResponse;

import java.util.stream.Collectors;

@Component
public class TicketMapper {

    public TicketResponse toResponse(Ticket ticket) {
        if (ticket == null) {
            return null;
        }
        return TicketResponse.builder()
                .id(ticket.getId())
                .subject(ticket.getSubject())
                .description(ticket.getDescription())
                .status(ticket.getStatus() != null ? ticket.getStatus().name() : null)
                .priority(ticket.getPriority() != null ? ticket.getPriority().name() : null)
                .createdById(ticket.getCreatedBy() != null ? ticket.getCreatedBy().getId() : null)
                .assignedMentorId(ticket.getAssignedMentor() != null ? ticket.getAssignedMentor().getId() : null)
                .externalReference(ticket.getExternalReference())
                .externalLink(ticket.getExternalLink())
                .createdAt(ticket.getCreatedAt())
                .updatedAt(ticket.getUpdatedAt())
                .build();
    }

    public Ticket toEntity(TicketCreateRequest request) {
        if (request == null) {
            return null;
        }
        return Ticket.builder()
                .subject(request.getSubject())
                .description(request.getDescription())
                .priority(request.getPriority() != null ? TicketPriority.valueOf(request.getPriority()) : null)
                .externalReference(request.getExternalReference())
                .externalLink(request.getExternalLink())
                .status(TicketStatus.NEW)
                .build();
    }

    public TicketStatus toStatus(String status) {
        if (status == null) {
            return null;
        }
        try {
            return TicketStatus.valueOf(status);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public TicketPriority toPriority(String priority) {
        if (priority == null) {
            return null;
        }
        try {
            return TicketPriority.valueOf(priority);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
