package com.example.busbooking.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BusRequest {

    @Schema(example = "Orange Travels", description = "Bus name")
    private String busName;

    @Schema(example = "Hyderabad", description = "Source location")
    private String source;

    @Schema(example = "Bangalore", description = "Destination location")
    private String destination;

    @Schema(example = "40", description = "Total number of seats")
    private int totalSeats;

    @Schema(example = "800", description = "Fare per seat")
    private double fare;
}
