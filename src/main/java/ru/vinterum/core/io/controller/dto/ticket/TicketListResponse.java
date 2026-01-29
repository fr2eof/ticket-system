package ru.vinterum.core.io.controller.dto.ticket;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Singular;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class TicketListResponse {
    @JsonProperty("tickets")
    @Singular("ticket")
    List<TicketResponse> tickets;

    @JsonProperty("total")
    Long total;
}
