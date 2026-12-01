package com.bus_service.service;

import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
//test
@Service
public class NotificationService {

    @Retryable(
            retryFor = RuntimeException.class,
            maxAttempts = 3,
            backoff = @Backoff(delay = 2000)
    )
    public void sendBookingConfirmation(
            Long bookingId,
            Long userId
    ) {

        System.out.println(
                "Booking confirmation sent for Booking Id : "
                        + bookingId
                        + " User Id : "
                        + userId
        );
    }

    @Recover
    public void recover(
            RuntimeException ex,
            Long bookingId,
            Long userId
    ) {

        System.out.println(
                "Notification failed after retries for Booking Id : "
                        + bookingId
        );
    }
}