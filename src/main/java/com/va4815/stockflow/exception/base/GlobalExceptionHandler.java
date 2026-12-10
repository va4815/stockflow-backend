package com.va4815.stockflow.exception.base;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    //
    @ExceptionHandler(BaseGlobalException.class)
    public ResponseEntity<ErrorResponse> handleBaseException(BaseGlobalException ex, HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.of(ex.getErrorCode(), ex.getMessage());
        log.debug("[traceId={}] Base global exception {} on {} {}: {}",
                error.traceId(), error.code(), request.getMethod(), request.getRequestURI(), ex.getMessage());
        return respond(error);
    }

    // general exception
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpected(Exception ex, HttpServletRequest request) {

        ResponseStatus annotated = AnnotatedElementUtils.findMergedAnnotation(ex.getClass(), ResponseStatus.class);
        if (annotated != null && annotated.code() != HttpStatus.INTERNAL_SERVER_ERROR) {
            HttpStatus status = annotated.code();
            ErrorCode code = ErrorCode.fromStatus(status);
            String message = annotated.reason().isBlank() ? code.getDefaultMessage() : annotated.reason();
            ErrorResponse error = ErrorResponse.of(code, message, status);
            log.debug("[traceId={}] @ResponseStatus({}) exception on {} {}",
                    error.traceId(), status, request.getMethod(), request.getRequestURI(), ex);
            return respond(error);
        }

        ErrorResponse error = ErrorResponse.of(ErrorCode.INTERNAL_ERROR);
        log.error("[traceId={}] Unhandled exception on {} {}",
                error.traceId(), request.getMethod(), request.getRequestURI(), ex);
        return respond(error);
    }

    // Authentication
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDenied(AccessDeniedException ex, HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.of(ErrorCode.FORBIDDEN);
        log.debug("[traceId={}] Access denied on {} {}: {}",
                error.traceId(), request.getMethod(), request.getRequestURI(), ex.getMessage());
        return respond(error);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuthentication(AuthenticationException ex, HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.of(ErrorCode.UNAUTHORIZED);
        log.debug("[traceId={}] Authentication failure on {} {}: {}",
                error.traceId(), request.getMethod(), request.getRequestURI(), ex.getMessage());
        return respond(error);
    }

    // private class
    private static ResponseEntity<ErrorResponse> respond(ErrorResponse error) {
        return ResponseEntity.status(error.status())
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);
    }

}
