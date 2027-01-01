package com.va4815.stockflow.exception;

import com.va4815.stockflow.exception.base.BaseGlobalException;
import com.va4815.stockflow.exception.base.ErrorCode;

public class KeycloakException extends BaseGlobalException {
    public KeycloakException(ErrorCode errorCode) {
        super(errorCode);
    }

    public KeycloakException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }

    public KeycloakException(ErrorCode errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }

}
