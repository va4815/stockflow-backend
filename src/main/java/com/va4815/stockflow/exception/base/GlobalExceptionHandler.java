package com.va4815.stockflow.exception.base;

import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.stream.Collectors;


@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    //
    @ExceptionHandler(BaseGlobalException.class)
    public ResponseEntity<ErrorResponse> handleBaseException(BaseGlobalException ex, HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.of(ex.getErrorCode(), ex.getMessage());
        log.info("Base global exception {} on {} {}: {}",
                error.code(), request.getMethod(), request.getRequestURI(), ex.getMessage());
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
            log.info("@ResponseStatus({}) exception on {} {}",
                    status, request.getMethod(), request.getRequestURI(), ex);
            return respond(error);
        }

        ErrorResponse error = ErrorResponse.of(ErrorCode.INTERNAL_ERROR);
        log.error("Unhandled exception on {} {}",
                request.getMethod(), request.getRequestURI(), ex);
        return respond(error);
    }

    // Authentication
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDenied(AccessDeniedException ex, HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.of(ErrorCode.FORBIDDEN);
        log.warn("Access denied on {} {}: {}",
                request.getMethod(), request.getRequestURI(), ex.getMessage());
        return respond(error);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ErrorResponse> handleAuthentication(AuthenticationException ex, HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.of(ErrorCode.UNAUTHORIZED);
        log.warn("Authentication failure on {} {}: {}",
                request.getMethod(), request.getRequestURI(), ex.getMessage());
        return respond(error);
    }

    // private class
    private static ResponseEntity<ErrorResponse> respond(ErrorResponse error) {
        return ResponseEntity.status(error.status())
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);
    }

    //
    @Override
    protected @Nullable ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .sorted()
                .collect(Collectors.joining(", "));
        ErrorResponse error = ErrorResponse.of(ErrorCode.BAD_REQUEST, message);
        return ResponseEntity.badRequest()
                .contentType(MediaType.APPLICATION_JSON)
                .body(error);
    }

}
