package ru.vinterum.core.io.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.vinterum.core.entity.Integration;
import ru.vinterum.core.service.IntegrationService;
import ru.vinterum.core.io.controller.dto.integration.IntegrationListResponse;
import ru.vinterum.core.io.controller.dto.integration.IntegrationResponse;
import ru.vinterum.core.io.controller.dto.integration.WebhookConfigRequest;
import ru.vinterum.core.io.controller.mapper.IntegrationMapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/integrations")
@RequiredArgsConstructor
public class IntegrationController {

    private final IntegrationService integrationService;
    private final IntegrationMapper integrationMapper;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IntegrationListResponse> getIntegrations() {
        List<Integration> integrations = integrationService.findAllActive();
        List<IntegrationResponse> responses = integrations.stream()
                .map(integrationMapper::toResponse)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(IntegrationListResponse.builder()
                .integrations(responses)
                .build());
    }

    @PostMapping("/{id}/webhooks")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IntegrationResponse> configureWebhook(
            @PathVariable UUID id,
            @Valid @RequestBody WebhookConfigRequest request) {
        
        Integration integration = integrationService.getById(id);
        integration.setWebhookUrl(request.getWebhookUrl());
        integration.setSecretKey(request.getSecretKey());
        
        Integration updated = integrationService.save(integration);
        
        return ResponseEntity.ok(integrationMapper.toResponse(updated));
    }
}
