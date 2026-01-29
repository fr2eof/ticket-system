package ru.vinterum.core.io.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.vinterum.core.service.MetricService;
import ru.vinterum.core.io.controller.dto.metric.MetricQueryRequest;
import ru.vinterum.core.io.controller.dto.metric.MetricResponse;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/metrics")
@RequiredArgsConstructor
public class MetricController {

    private final MetricService metricService;

    @PostMapping("/query")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<MetricResponse> queryMetrics(@RequestBody MetricQueryRequest request) {
        Map<String, Object> data;
        
        switch (request.getMetricType()) {
            case "ticket_status_counts":
                data = metricService.getTicketMetricsByStatus(
                        request.getStartDate(),
                        request.getEndDate()
                );
                break;
            case "average_response_time":
                UUID mentorId = request.getFilters() != null && request.getFilters().containsKey("mentorId") 
                        ? UUID.fromString(request.getFilters().get("mentorId").toString())
                        : null;
                data = metricService.getAverageResponseTime(
                        mentorId,
                        request.getStartDate(),
                        request.getEndDate()
                );
                break;
            default:
                return ResponseEntity.badRequest().build();
        }
        
        MetricResponse response = MetricResponse.builder()
                .metricType(request.getMetricType())
                .value(data.get("totalTickets") != null ? data.get("totalTickets") : data.get("averageResponseTimeMinutes"))
                .data(data)
                .computedAt(LocalDateTime.now())
                .build();
        
        return ResponseEntity.ok(response);
    }
}
