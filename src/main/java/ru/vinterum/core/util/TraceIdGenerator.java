package ru.vinterum.core.util;

import org.slf4j.MDC;

import java.util.UUID;

public final class TraceIdGenerator {
    private static final String TRACE_ID_KEY = "traceId";

    private TraceIdGenerator() {
    }

    public static String generateAndSet() {
        String traceId = UUID.randomUUID().toString();
        MDC.put(TRACE_ID_KEY, traceId);
        return traceId;
    }

    public static String getCurrent() {
        return MDC.get(TRACE_ID_KEY);
    }

    public static void set(String traceId) {
        if (traceId != null && !traceId.isBlank()) {
            MDC.put(TRACE_ID_KEY, traceId);
        }
    }

    public static void clear() {
        MDC.remove(TRACE_ID_KEY);
    }
}
