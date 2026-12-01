package com.bus_service.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateRouteRequest(

        @NotBlank(message = "Source is required")
        String source,

        @NotBlank(message = "Destination is required")
        String destination

) {
}