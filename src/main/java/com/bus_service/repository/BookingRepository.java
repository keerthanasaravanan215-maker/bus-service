package com.bus_service.repository;


import com.bus_service.entity.Booking;
import com.bus_service.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByBusAndSeatNumber(
            Bus bus,
            Integer seatNumber
    );

    List<Booking> findByUserId(Long userId);
    List<Booking> findByBus(Bus bus);
}
