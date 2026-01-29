package ru.vinterum.core.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.vinterum.core.entity.Ticket;
import ru.vinterum.core.entity.TicketStatus;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MetricService {
    private final TicketService ticketService;

    @Transactional(readOnly = true)
    public Map<String, Object> getTicketMetricsByStatus(LocalDateTime startDate, LocalDateTime endDate) {
        List<Ticket> allTickets = ticketService.findAllByStatus(TicketStatus.NEW);
        // Здесь можно добавить фильтрацию по датам, если добавить соответствующие методы в репозиторий
        
        Map<String, Long> statusCounts = new HashMap<>();
        for (TicketStatus status : TicketStatus.values()) {
            statusCounts.put(status.name(), (long) ticketService.findAllByStatus(status).size());
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("statusCounts", statusCounts);
        result.put("totalTickets", allTickets.size());
        result.put("computedAt", LocalDateTime.now());
        
        return result;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getAverageResponseTime(UUID mentorId, LocalDateTime startDate, LocalDateTime endDate) {
        // Упрощенная реализация - в реальности нужно вычислять время между сообщениями
        Map<String, Object> result = new HashMap<>();
        result.put("averageResponseTimeMinutes", 0L);
        result.put("computedAt", LocalDateTime.now());
        return result;
    }
}
