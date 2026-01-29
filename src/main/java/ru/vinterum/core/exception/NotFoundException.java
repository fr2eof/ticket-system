package ru.vinterum.core.exception;

import java.util.Map;

public abstract class NotFoundException extends ApplicationException {
    protected NotFoundException(String code, String message) {
        super(code, message);
    }

    protected NotFoundException(String code, String message, Map<String, String> params) {
        super(code, message, params);
    }
}
