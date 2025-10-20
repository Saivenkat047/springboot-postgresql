package com.example.busbooking.service;

import com.example.busbooking.dto.BusRequest;
import com.example.busbooking.model.Bus;
import com.example.busbooking.repository.BusRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BusService {

    private final BusRepository busRepository;

    public BusService(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    public Bus getBus(Long id){
        return busRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Bus not found with ID: " + id));
    }

    public Bus addBus(BusRequest request) {
        Bus bus = new Bus();
        bus.setBusName(request.getBusName());
        bus.setSource(request.getSource());
        bus.setDestination(request.getDestination());
        bus.setTotalSeats(request.getTotalSeats());
        bus.setFare(request.getFare());
        return busRepository.save(bus);
    }

    public Bus updateBus(Long id, BusRequest request) {
        return busRepository.findById(id)
                .map(bus -> {
                    bus.setBusName(request.getBusName());
                    bus.setSource(request.getSource());
                    bus.setDestination(request.getDestination());
                    bus.setTotalSeats(request.getTotalSeats());
                    bus.setFare(request.getFare());
                    return busRepository.save(bus);
                })
                .orElseThrow(() -> new RuntimeException("Bus not found"));
    }

    public void deleteBus(Long id) {
        busRepository.deleteById(id);
    }
}
