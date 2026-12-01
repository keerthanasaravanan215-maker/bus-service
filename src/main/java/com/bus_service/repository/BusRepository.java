package com.bus_service.repository;

import com.bus_service.entity.Bus;
import com.bus_service.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BusRepository extends JpaRepository<Bus, Long> {

    List<Bus> findByRoute(Route route);
}