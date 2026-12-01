package com.bus_service.dto;

public record BusResponse(
        Long id,
        String busNumber,
        String busName,
        Integer totalSeats,
        Long routeId
) {
}