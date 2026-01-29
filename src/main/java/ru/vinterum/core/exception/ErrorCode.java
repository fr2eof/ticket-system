package ru.vinterum.core.exception;

public enum ErrorCode {
    // User errors
    USER_NOT_FOUND,
    USER_ALREADY_EXISTS,
    
    // Ticket errors
    TICKET_NOT_FOUND,
    TICKET_INVALID_STATUS_TRANSITION,
    
    // Message errors
    MESSAGE_NOT_FOUND,
    
    // Course material errors
    COURSE_MATERIAL_NOT_FOUND,
    
    // Integration errors
    INTEGRATION_NOT_FOUND,
    WEBHOOK_VALIDATION_FAILED,
    
    // Auth errors
    AUTHENTICATION_FAILED,
    INVALID_TOKEN,
    TOKEN_EXPIRED,
    ACCESS_DENIED,
    
    // Validation errors
    VALIDATION_FAILED,
    
    // General errors
    INTERNAL_ERROR
}
