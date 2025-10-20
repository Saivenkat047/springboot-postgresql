package com.example.busbooking.controller;

import com.example.busbooking.dto.BusRequest;
import com.example.busbooking.model.Bus;
import com.example.busbooking.service.BusService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/buses")
@CrossOrigin(origins = "*")
public class BusController {

    private final BusService busService;

    public BusController(BusService busService) {
        this.busService = busService;
    }

    @Operation(summary = "Get a bus by ID", description = "Returns a single bus")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Bus found"),
            @ApiResponse(responseCode = "404", description = "Bus not found"),
            @ApiResponse(responseCode = "400", description = "Invalid ID supplied"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{id}")
    public Bus getBusById(@PathVariable Long id) {
        return busService.getBus(id);
    }

    @GetMapping
    public List<Bus> getAllBuses() {
        return busService.getAllBuses();
    }

    @PostMapping
    public Bus addBus(@RequestBody BusRequest busRequest) {
        return busService.addBus(busRequest);
    }

    @PutMapping("/{id}")
    public Bus updateBus(@PathVariable Long id, @RequestBody BusRequest busRequest) {
        return busService.updateBus(id, busRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteBus(@PathVariable Long id) {
        busService.deleteBus(id);
    }
}
