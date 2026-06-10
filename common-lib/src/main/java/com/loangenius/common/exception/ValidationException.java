package com.loangenius.common.exception;

public class ValidationException extends ServiceException {
    public ValidationException(String message) {
        super("VALIDATION_FAILED", message);
    }
}
