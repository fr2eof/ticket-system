package startup.tisketsytem.core.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import startup.tisketsytem.core.entity.Role;
import startup.tisketsytem.core.entity.Ticket;
import startup.tisketsytem.core.entity.TicketStatus;
import startup.tisketsytem.core.entity.User;
import startup.tisketsytem.core.exception.TicketNotFoundException;
import startup.tisketsytem.core.exception.TicketStatusTransitionException;
import startup.tisketsytem.core.repository.TicketRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {

    @Mock
    private TicketRepository repository;

    @InjectMocks
    private TicketService ticketService;

    private Ticket testTicket;
    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(UUID.randomUUID())
                .email("user@example.com")
                .role(Role.USER)
                .build();

        testTicket = Ticket.builder()
                .id(UUID.randomUUID())
                .subject("Test Ticket")
                .description("Test Description")
                .status(TicketStatus.NEW)
                .createdBy(testUser)
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Test
    void getById_WhenTicketExists_ShouldReturnTicket() {
        when(repository.findById(testTicket.getId())).thenReturn(Optional.of(testTicket));

        Ticket result = ticketService.getById(testTicket.getId());

        assertNotNull(result);
        assertEquals(testTicket.getId(), result.getId());
        assertEquals(testTicket.getSubject(), result.getSubject());
        verify(repository, times(1)).findById(testTicket.getId());
    }

    @Test
    void getById_WhenTicketNotExists_ShouldThrowException() {
        UUID nonExistentId = UUID.randomUUID();
        when(repository.findById(nonExistentId)).thenReturn(Optional.empty());

        assertThrows(TicketNotFoundException.class, () -> ticketService.getById(nonExistentId));
        verify(repository, times(1)).findById(nonExistentId);
    }

    @Test
    void updateStatus_WhenValidTransition_ShouldUpdateStatus() {
        when(repository.findById(testTicket.getId())).thenReturn(Optional.of(testTicket));
        when(repository.save(any(Ticket.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Ticket result = ticketService.updateStatus(testTicket, TicketStatus.IN_PROGRESS);

        assertEquals(TicketStatus.IN_PROGRESS, result.getStatus());
        verify(repository, times(1)).save(any(Ticket.class));
    }

    @Test
    void updateStatus_WhenInvalidTransition_ShouldThrowException() {
        testTicket.setStatus(TicketStatus.CLOSED);
        when(repository.findById(testTicket.getId())).thenReturn(Optional.of(testTicket));

        assertThrows(TicketStatusTransitionException.class, 
                () -> ticketService.updateStatus(testTicket, TicketStatus.NEW));
        verify(repository, never()).save(any(Ticket.class));
    }

    @Test
    void save_ShouldReturnSavedTicket() {
        when(repository.save(any(Ticket.class))).thenReturn(testTicket);

        Ticket result = ticketService.save(testTicket);

        assertNotNull(result);
        assertEquals(testTicket.getId(), result.getId());
        verify(repository, times(1)).save(testTicket);
    }
}
