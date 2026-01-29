package ru.vinterum.core.io.controller.mapper;

import org.springframework.stereotype.Component;
import ru.vinterum.core.entity.Integration;
import ru.vinterum.core.io.controller.dto.integration.IntegrationResponse;

@Component
public class IntegrationMapper {

    public IntegrationResponse toResponse(Integration integration) {
        if (integration == null) {
            return null;
        }
        return IntegrationResponse.builder()
                .id(integration.getId())
                .name(integration.getName())
                .webhookUrl(integration.getWebhookUrl())
                .isActive(integration.getIsActive())
                .createdAt(integration.getCreatedAt())
                .updatedAt(integration.getUpdatedAt())
                .build();
    }
}
