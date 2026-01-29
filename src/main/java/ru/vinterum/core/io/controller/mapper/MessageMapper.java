package ru.vinterum.core.io.controller.mapper;

import org.springframework.stereotype.Component;
import ru.vinterum.core.entity.MessageSource;
import ru.vinterum.core.entity.TicketMessage;
import ru.vinterum.core.io.controller.dto.message.MessageCreateRequest;
import ru.vinterum.core.io.controller.dto.message.MessageResponse;

@Component
public class MessageMapper {

    public MessageResponse toResponse(TicketMessage message) {
        if (message == null) {
            return null;
        }
        return MessageResponse.builder()
                .id(message.getId())
                .ticketId(message.getTicket() != null ? message.getTicket().getId() : null)
                .message(message.getMessage())
                .authorId(message.getAuthor() != null ? message.getAuthor().getId() : null)
                .source(message.getSource() != null ? message.getSource().name() : null)
                .externalReference(message.getExternalReference())
                .metadata(message.getMetadata())
                .createdAt(message.getCreatedAt())
                .build();
    }

    public TicketMessage toEntity(MessageCreateRequest request) {
        if (request == null) {
            return null;
        }
        return TicketMessage.builder()
                .message(request.getMessage())
                .source(request.getSource() != null ? MessageSource.valueOf(request.getSource()) : MessageSource.INTERNAL)
                .externalReference(request.getExternalReference())
                .metadata(request.getMetadata())
                .build();
    }

    public MessageSource toSource(String source) {
        if (source == null) {
            return MessageSource.INTERNAL;
        }
        try {
            return MessageSource.valueOf(source);
        } catch (IllegalArgumentException e) {
            return MessageSource.INTERNAL;
        }
    }
}
