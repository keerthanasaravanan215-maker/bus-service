package com.bus_service.controller;

import com.bus_service.dto.CreateRouteRequest;
import com.bus_service.dto.RouteResponse;
import com.bus_service.entity.Route;
import com.bus_service.service.RouteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;
import com.bus_service.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;



@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ApiResponse<RouteResponse> createRoute(
            @Valid @RequestBody CreateRouteRequest request
    ) {

        return new ApiResponse<>(
                true,
                "Route created successfully",
                routeService.createRoute(request)
        );
    }
    @GetMapping
    public ApiResponse<List<Route>> getAllRoutes() {

        return new ApiResponse<>(
                true,
                "Routes fetched successfully",
                routeService.getAllRoutes()
        );
    }
    @GetMapping("/{id}")
    public ApiResponse<Route> getRouteById(
            @PathVariable Long id
    ) {

        return new ApiResponse<>(
                true,
                "Route fetched successfully",
                routeService.getRouteById(id)
        );
    }

}