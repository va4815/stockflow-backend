package com.va4815.stockflow.exception.base;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import org.slf4j.MDC;
import org.springframework.http.HttpStatusCode;

import java.util.UUID;

@JsonPropertyOrder({"code", "message", "status", "traceId"})
public record ErrorResponse(String code, String message, int status, String traceId) {

    private static final String TRACE_ID_MDC_KEY = "traceId";

    public static ErrorResponse of(ErrorCode code) {
        return of(code, code.getDefaultMessage(), code.getStatus());
    }

    public static ErrorResponse of(ErrorCode code, String message) {
        return of(code, message, code.getStatus());
    }

    public static ErrorResponse of(ErrorCode code, String message, HttpStatusCode status) {
        return new ErrorResponse(code.name(), message, status.value(), currentTraceId());
    }


    private static String currentTraceId() {
        String traceId = MDC.get(TRACE_ID_MDC_KEY);
        if (traceId != null && !traceId.isBlank()) {
            return traceId;
        }
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }
}
