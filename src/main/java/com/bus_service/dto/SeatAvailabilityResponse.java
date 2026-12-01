package com.bus_service.dto;

import java.util.List;

public record SeatAvailabilityResponse(
        Long busId,
        Integer totalSeats,
        Integer availableSeats,
        List<Integer> bookedSeats
) {
}