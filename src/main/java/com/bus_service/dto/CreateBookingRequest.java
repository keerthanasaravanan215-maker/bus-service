package com.bus_service.dto;


public record CreateBookingRequest(
        Long userId,
        Long busId,
        Integer seatNumber
) {
}
