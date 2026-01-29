package ru.vinterum.core.io.controller.dto.message;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Singular;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.util.List;

@Value
@Builder(toBuilder = true)
@Jacksonized
public class MessageListResponse {
    @JsonProperty("messages")
    @Singular("message")
    List<MessageResponse> messages;
}
