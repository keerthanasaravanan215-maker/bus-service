package com.bus_service.dto;

public record CreateBusRequest(
        String busNumber,
        String busName,
        Integer totalSeats,
        Long routeId
) {
}
