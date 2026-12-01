package com.bus_service.service;
import java.util.List;

import com.bus_service.dto.BookingResponse;
import com.bus_service.dto.CreateBookingRequest;
import com.bus_service.entity.Booking;
import com.bus_service.entity.Bus;
import com.bus_service.repository.BookingRepository;
import com.bus_service.repository.BusRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BusRepository busRepository;
    private final NotificationService notificationService;
    private static final Logger logger =
            LoggerFactory.getLogger(BookingService.class);
    public BookingService(
            BookingRepository bookingRepository,
            BusRepository busRepository,
            NotificationService notificationService
    ) {
        this.bookingRepository = bookingRepository;
        this.busRepository = busRepository;
        this.notificationService = notificationService;
    }

    public BookingResponse createBooking(
            CreateBookingRequest request
    ) {

        Bus bus = busRepository.findById(request.busId())
                .orElseThrow(() ->
                        new RuntimeException("Bus not found"));

        Booking booking = new Booking();
        booking.setUserId(request.userId());
        booking.setSeatNumber(request.seatNumber());
        booking.setStatus("CONFIRMED");
        booking.setBus(bus);
        logger.info(
                "Creating booking for user {} seat {}",
                request.userId(),
                request.seatNumber()
        );

        try {

            Booking savedBooking =
                    bookingRepository.save(booking);
            notificationService.sendBookingConfirmation(
                    savedBooking.getId(),
                    savedBooking.getUserId()
            );
            logger.info(
                    "Booking created successfully with id {}",
                    savedBooking.getId()
            );
            return new BookingResponse(
                    savedBooking.getId(),
                    savedBooking.getUserId(),
                    savedBooking.getBus().getId(),
                    savedBooking.getSeatNumber(),
                    savedBooking.getStatus()
            );

        } catch (DataIntegrityViolationException ex) {
            logger.error(
                    "Seat already booked for bus {} seat {}",
                    request.busId(),
                    request.seatNumber()
            );
            throw new RuntimeException(
                    "Seat already booked"
            );

        }

    }
    public List<BookingResponse> getBookingHistory(
            Long userId
    ) {

        return bookingRepository.findByUserId(userId)
                .stream()
                .map(booking -> new BookingResponse(
                        booking.getId(),
                        booking.getUserId(),
                        booking.getBus().getId(),
                        booking.getSeatNumber(),
                        booking.getStatus()
                ))
                .toList();
    }
    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepository
                .findById(bookingId)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        booking.setStatus("CANCELLED");
        logger.info(
                "Cancelling booking {}",
                bookingId
        );
        bookingRepository.save(booking);
        logger.info(
                "Booking {} cancelled successfully",
                bookingId
        );
    }
}
