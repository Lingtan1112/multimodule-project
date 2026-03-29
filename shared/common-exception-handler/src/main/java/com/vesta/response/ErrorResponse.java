package com.vesta.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ErrorResponse {
    private String errorCode;
    private String message;
    private LocalDateTime timestamp;
    private int status;
    private Map<String, String> validationErrors; // For JSR-303 @Valid errors
}