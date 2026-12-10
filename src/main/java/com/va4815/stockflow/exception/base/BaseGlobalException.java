package com.va4815.stockflow.exception.base;

import java.util.Objects;

public class BaseGlobalException extends RuntimeException {

    private final ErrorCode errorCode;

    public BaseGlobalException(ErrorCode errorCode) {
        this(errorCode, errorCode.getDefaultMessage());
    }

    public BaseGlobalException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = Objects.requireNonNull(errorCode, "errorCode must not be null");
    }

    public BaseGlobalException(ErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = Objects.requireNonNull(errorCode, "errorCode must not be null");
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
