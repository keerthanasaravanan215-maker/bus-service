package com.bus_service.service;

import com.bus_service.dto.BusResponse;
import com.bus_service.dto.CreateBusRequest;
import com.bus_service.entity.Bus;
import com.bus_service.repository.BusRepository;
import org.springframework.stereotype.Service;
import com.bus_service.entity.Route;
import com.bus_service.repository.RouteRepository;
import com.bus_service.dto.SeatAvailabilityResponse;
import com.bus_service.entity.Booking;
import com.bus_service.repository.BookingRepository;
import java.util.List;

@Service
public class BusService {

    private final BusRepository busRepository;
    private final RouteRepository routeRepository;
    private final BookingRepository bookingRepository;
    public BusService(
            BusRepository busRepository,
            RouteRepository routeRepository,
            BookingRepository bookingRepository
    ) {
        this.busRepository = busRepository;
        this.routeRepository = routeRepository;
        this.bookingRepository = bookingRepository;
    }



    public BusResponse createBus(CreateBusRequest request) {

        Route route = routeRepository.findById(request.routeId())
                .orElseThrow(() -> new RuntimeException("Route not found"));

        Bus bus = new Bus();
        bus.setBusNumber(request.busNumber());
        bus.setBusName(request.busName());
        bus.setTotalSeats(request.totalSeats());
        bus.setRoute(route);

        Bus savedBus = busRepository.save(bus);

        return new BusResponse(
                savedBus.getId(),
                savedBus.getBusNumber(),
                savedBus.getBusName(),
                savedBus.getTotalSeats(),
                savedBus.getRoute().getId()
        );
    }

    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }
    public Bus getBusById(Long id) {
        return busRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bus not found"));
    }
    public List<Bus> searchBuses(
            String source,
            String destination
    ) {

        Route route = routeRepository
                .findBySourceAndDestination(source, destination)
                .orElseThrow(() -> new RuntimeException("Route not found"));

        return busRepository.findByRoute(route);
    }
    public SeatAvailabilityResponse getSeatAvailability(
            Long busId
    ) {

        Bus bus = busRepository.findById(busId)
                .orElseThrow(() ->
                        new RuntimeException("Bus not found"));

        List<Booking> bookings =
                bookingRepository.findByBus(bus);

        List<Integer> bookedSeats =
                bookings.stream()
                        .filter(booking ->
                                "CONFIRMED".equals(
                                        booking.getStatus()
                                ))
                        .map(Booking::getSeatNumber)
                        .toList();

        int availableSeats =
                bus.getTotalSeats() - bookedSeats.size();

        return new SeatAvailabilityResponse(
                bus.getId(),
                bus.getTotalSeats(),
                availableSeats,
                bookedSeats
        );
    }


}