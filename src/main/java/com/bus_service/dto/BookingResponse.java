package com.bus_service.dto;

public record BookingResponse(
        Long bookingId,
        Long userId,
        Long busId,
        Integer seatNumber,
        String status
) {
}