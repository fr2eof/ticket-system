package ru.vinterum.core.exception;

import lombok.Getter;
import lombok.NonNull;
import org.slf4j.MDC;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Getter
public abstract class ApplicationException extends RuntimeException {
    public static final String MESSAGE_PARAM = "message";
    public static final String MDC_TRACE_ID_PARAM = "traceId";
    public static final String MDC_TRACE_ID_ALT_PARAM = "trace_id";

    @NonNull
    private final String code;
    private final String traceId;
    private final Map<String, String> params;

    protected ApplicationException(String code, String message) {
        this(code, message, null, null);
    }

    protected ApplicationException(String code, String message, Throwable cause) {
        this(code, message, cause, null);
    }

    protected ApplicationException(String code, String message, Map<String, String> params) {
        this(code, message, null, params);
    }

    /**
     * Создает исключение с кодом, сообщением, причиной и дополнительными параметрами
     *
     * @param code    код ошибки
     * @param message сообщение об ошибке
     * @param cause   причина исключения
     * @param params  дополнительные параметры
     */
    protected ApplicationException(@NonNull String code, String message, Throwable cause, Map<String, String> params) {
        super(message, cause);
        var actualParams = new HashMap<String, String>();
        if (params != null) {
            actualParams.putAll(params);
        }
        if (message != null && !actualParams.containsKey(MESSAGE_PARAM)) {
            actualParams.put(MESSAGE_PARAM, message);
        }
        var traceId = MDC.get(MDC_TRACE_ID_PARAM);
        if (traceId == null || traceId.isBlank()) {
            traceId = MDC.get(MDC_TRACE_ID_ALT_PARAM);
        }
        this.code = code;
        this.traceId = traceId;
        this.params = Collections.unmodifiableMap(actualParams);
    }
}
