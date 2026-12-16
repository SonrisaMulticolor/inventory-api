package com.inventory.api.exception;

import java.time.LocalDateTime;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;

public class ApiErrorResponse {
    
    @Schema(
        description = "Date and time when the error occurred",
        example = "2026-12-16T10:30:00"
    )
    private LocalDateTime timestamp;

    @Schema(
        description = "Status code",
        example = "404"
    )
    private int status;

    @Schema(
        description = "Error type",
        example = "Not Found"
    )
    private String error;

    @Schema(
        description = "Error message",
        example = "Product not found with id: 99"
    )
    private String message;

    @Schema(
        description = "Details for each field error",
        example = "{\"sku\":\"SKU already exists\"}"
    )
    private Map<String, String> details;

    @Schema(
        description = "Request URI that generated the error",
        example = "/api/v1/products/99"
    )
    private String path;

    public ApiErrorResponse(LocalDateTime timestamp, int status, String error, String message,
            Map<String, String> details, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.details = details;
        this.path = path;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public Map<String, String> getDetails() {
        return details;
    }

    public String getPath() {
        return path;
    }

    

}
