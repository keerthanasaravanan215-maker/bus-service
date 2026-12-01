package com.bus_service.dto;

public record ApiResponse<T>(
        boolean success,
        String message,
        T data
) {
}