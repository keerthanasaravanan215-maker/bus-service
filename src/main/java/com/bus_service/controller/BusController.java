package com.bus_service.controller;

import com.bus_service.dto.BusResponse;
import com.bus_service.dto.CreateBusRequest;
import com.bus_service.entity.Bus;
import com.bus_service.service.BusService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import com.bus_service.dto.ApiResponse;
import com.bus_service.dto.SeatAvailabilityResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
@RestController
@RequestMapping("/api/buses")
public class BusController {

    private final BusService busService;

    public BusController(BusService busService) {
        this.busService = busService;
    }

    @GetMapping("/health")
    public String health() {
        return "Bus Service Up";
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ApiResponse<BusResponse> createBus(
            @Valid @RequestBody CreateBusRequest request
    ) {

        return new ApiResponse<>(
                true,
                "Bus created successfully",
                busService.createBus(request)
        );
    }

    @GetMapping
    public ApiResponse<List<Bus>> getAllBuses() {

        return new ApiResponse<>(
                true,
                "Buses fetched successfully",
                busService.getAllBuses()
        );
    }


    @GetMapping("/{id}")
    public ApiResponse<Bus> getBusById(
            @PathVariable Long id
    ) {

        return new ApiResponse<>(
                true,
                "Bus fetched successfully",
                busService.getBusById(id)
        );
    }
    @GetMapping("/search")
    public ApiResponse<List<Bus>> searchBuses(
            @RequestParam String source,
            @RequestParam String destination
    ) {

        return new ApiResponse<>(
                true,
                "Buses fetched successfully",
                busService.searchBuses(
                        source,
                        destination
                )
        );
    }
    @GetMapping("/{id}/availability")
    public ApiResponse<SeatAvailabilityResponse> getSeatAvailability(
            @PathVariable Long id
    ) {

        return new ApiResponse<>(
                true,
                "Seat availability fetched successfully",
                busService.getSeatAvailability(id)
        );
    }
}