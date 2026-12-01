package com.bus_service.controller;

import java.util.List;

import com.bus_service.dto.ApiResponse;
import com.bus_service.dto.BookingResponse;
import com.bus_service.dto.CreateBookingRequest;
import com.bus_service.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(
            BookingService bookingService
    ) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<BookingResponse> createBooking(
            @Valid @RequestBody CreateBookingRequest request
    ) {

        return new ApiResponse<>(
                true,
                "Booking created successfully",
                bookingService.createBooking(request)
        );
    }

    @GetMapping("/users/{userId}")
    public ApiResponse<List<BookingResponse>> getBookingHistory(
            @PathVariable Long userId
    ) {

        return new ApiResponse<>(
                true,
                "Booking history fetched successfully",
                bookingService.getBookingHistory(userId)
        );
    }

    @DeleteMapping("/{bookingId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelBooking(
            @PathVariable Long bookingId
    ) {
        bookingService.cancelBooking(bookingId);
    }
}
