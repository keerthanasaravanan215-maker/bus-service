package com.bus_service.service;

import com.bus_service.dto.CreateRouteRequest;
import com.bus_service.dto.RouteResponse;
import com.bus_service.entity.Route;
import com.bus_service.repository.RouteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class RouteService {

    private final RouteRepository routeRepository;

    public RouteService(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    public RouteResponse createRoute(CreateRouteRequest request) {

        Route route = new Route();
        route.setSource(request.source());
        route.setDestination(request.destination());

        Route savedRoute = routeRepository.save(route);

        return new RouteResponse(
                savedRoute.getId(),
                savedRoute.getSource(),
                savedRoute.getDestination()
        );
    }
    public Route getRouteById(Long id) {

        return routeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Route not found"));
    }

    public List<Route> getAllRoutes(){
        return routeRepository.findAll();
    }
}