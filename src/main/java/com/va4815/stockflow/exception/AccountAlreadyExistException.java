package com.va4815.stockflow.exception;

import com.va4815.stockflow.exception.base.BaseGlobalException;
import com.va4815.stockflow.exception.base.ErrorCode;

public class AccountAlreadyExistException extends BaseGlobalException {

    public AccountAlreadyExistException(ErrorCode errorCode) {
        super(errorCode);
    }

    public AccountAlreadyExistException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }

    public AccountAlreadyExistException(ErrorCode errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }
}
