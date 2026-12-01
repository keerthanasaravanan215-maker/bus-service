package com.bus_service.dto;

public record RouteResponse(
        Long id,
        String source,
        String destination
) {
}