package ru.vinterum.core.io.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import ru.vinterum.core.entity.Role;
import ru.vinterum.core.entity.Ticket;
import ru.vinterum.core.entity.TicketStatus;
import ru.vinterum.core.entity.User;
import ru.vinterum.core.service.TicketMessageService;
import ru.vinterum.core.service.TicketService;
import ru.vinterum.core.service.UserService;
import ru.vinterum.core.io.controller.dto.message.MessageCreateRequest;
import ru.vinterum.core.io.controller.dto.message.MessageListResponse;
import ru.vinterum.core.io.controller.dto.message.MessageResponse;
import ru.vinterum.core.io.controller.dto.ticket.*;
import ru.vinterum.core.io.controller.mapper.MessageMapper;
import ru.vinterum.core.io.controller.mapper.TicketMapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;
    private final TicketMessageService messageService;
    private final UserService userService;
    private final TicketMapper ticketMapper;
    private final MessageMapper messageMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR', 'USER')")
    public ResponseEntity<TicketListResponse> getTickets(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) UUID mentorId,
            Authentication authentication) {
        
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User currentUser = userService.getById(currentUserId);
        
        List<Ticket> tickets;
        if (currentUser.getRole() == Role.USER) {
            tickets = ticketService.findAllByCreatedById(currentUserId);
        } else if (currentUser.getRole() == Role.MENTOR) {
            if (mentorId != null && !mentorId.equals(currentUserId)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
            tickets = ticketService.findAllByAssignedMentorId(currentUserId);
        } else {
            // ADMIN
            if (status != null) {
                tickets = ticketService.findAllByStatus(TicketStatus.valueOf(status));
            } else if (mentorId != null) {
                tickets = ticketService.findAllByAssignedMentorId(mentorId);
            } else {
                tickets = ticketService.findAllByStatus(TicketStatus.NEW);
            }
        }

        List<TicketResponse> ticketResponses = tickets.stream()
                .map(ticketMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(TicketListResponse.builder()
                .tickets(ticketResponses)
                .total((long) ticketResponses.size())
                .build());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR', 'USER')")
    public ResponseEntity<TicketResponse> createTicket(
            @Valid @RequestBody TicketCreateRequest request,
            Authentication authentication) {
        
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User currentUser = userService.getById(currentUserId);
        
        Ticket ticket = ticketMapper.toEntity(request);
        ticket.setCreatedBy(currentUser);
        
        Ticket savedTicket = ticketService.save(ticket);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ticketMapper.toResponse(savedTicket));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR', 'USER')")
    public ResponseEntity<TicketResponse> getTicket(
            @PathVariable UUID id,
            Authentication authentication) {
        
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User currentUser = userService.getById(currentUserId);
        Ticket ticket = ticketService.getById(id);
        
        // Проверка доступа
        if (currentUser.getRole() == Role.USER && !ticket.getCreatedBy().getId().equals(currentUserId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        if (currentUser.getRole() == Role.MENTOR && 
            ticket.getAssignedMentor() != null && 
            !ticket.getAssignedMentor().getId().equals(currentUserId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        
        return ResponseEntity.ok(ticketMapper.toResponse(ticket));
    }

    @PostMapping("/{id}/messages")
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR', 'USER')")
    public ResponseEntity<MessageResponse> addMessage(
            @PathVariable UUID id,
            @Valid @RequestBody MessageCreateRequest request,
            Authentication authentication) {
        
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User currentUser = userService.getById(currentUserId);
        Ticket ticket = ticketService.getById(id);
        
        // Проверка доступа
        if (currentUser.getRole() == Role.USER && !ticket.getCreatedBy().getId().equals(currentUserId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        
        var message = messageMapper.toEntity(request);
        message.setTicket(ticket);
        message.setAuthor(currentUser);
        
        var savedMessage = messageService.save(message);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(messageMapper.toResponse(savedMessage));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR')")
    public ResponseEntity<TicketResponse> updateStatus(
            @PathVariable UUID id,
            @Valid @RequestBody TicketStatusUpdateRequest request,
            Authentication authentication) {
        
        UUID currentUserId = (UUID) authentication.getPrincipal();
        Ticket ticket = ticketService.getById(id);
        
        // Проверка доступа для ментора
        User currentUser = userService.getById(currentUserId);
        if (currentUser.getRole() == Role.MENTOR && 
            (ticket.getAssignedMentor() == null || !ticket.getAssignedMentor().getId().equals(currentUserId))) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        
        TicketStatus newStatus = ticketMapper.toStatus(request.getStatus());
        if (newStatus == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        
        Ticket updatedTicket = ticketService.updateStatus(ticket, newStatus);
        
        return ResponseEntity.ok(ticketMapper.toResponse(updatedTicket));
    }

    @PatchMapping("/{id}/assign")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TicketResponse> assignTicket(
            @PathVariable UUID id,
            @Valid @RequestBody TicketAssignRequest request) {
        
        Ticket ticket = ticketService.getById(id);
        User mentor = userService.getById(request.getMentorId());
        
        if (mentor.getRole() != Role.MENTOR) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        
        ticket.setAssignedMentor(mentor);
        Ticket updatedTicket = ticketService.save(ticket);
        
        return ResponseEntity.ok(ticketMapper.toResponse(updatedTicket));
    }

    @GetMapping("/{id}/messages")
    @PreAuthorize("hasAnyRole('ADMIN', 'MENTOR', 'USER')")
    public ResponseEntity<MessageListResponse> getMessages(
            @PathVariable UUID id,
            Authentication authentication) {
        
        UUID currentUserId = (UUID) authentication.getPrincipal();
        User currentUser = userService.getById(currentUserId);
        Ticket ticket = ticketService.getById(id);
        
        // Проверка доступа
        if (currentUser.getRole() == Role.USER && !ticket.getCreatedBy().getId().equals(currentUserId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        
        var messages = messageService.findAllByTicketId(id);
        List<MessageResponse> messageResponses = messages.stream()
                .map(messageMapper::toResponse)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(MessageListResponse.builder()
                .messages(messageResponses)
                .build());
    }
}
