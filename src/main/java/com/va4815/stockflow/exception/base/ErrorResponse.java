package com.va4815.stockflow.exception.base;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.slf4j.MDC;
import org.springframework.http.HttpStatusCode;

import java.time.Instant;
import java.util.UUID;

@JsonPropertyOrder({"traceId", "code", "status", "message", "timestamp"})
public record ErrorResponse(String traceId, String code, int status, String message, Instant timestamp) {

    private static final String TRACE_ID_MDC_KEY = "traceId";

    public static ErrorResponse of(ErrorCode code) {
        return of(code, code.getDefaultMessage(), code.getStatus());
    }

    public static ErrorResponse of(ErrorCode code, String message) {
        return of(code, message, code.getStatus());
    }

    public static ErrorResponse of(ErrorCode code, String message, HttpStatusCode status) {
        return new ErrorResponse(currentTraceId(), code.name(), status.value(), message, Instant.now());
    }


    private static String currentTraceId() {
        String traceId = MDC.get(TRACE_ID_MDC_KEY);
        if (traceId != null && !traceId.isBlank()) {
            return traceId;
        }
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }
}
