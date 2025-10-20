package com.example.busbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.busbooking.model.Bus;

public interface BusRepository extends JpaRepository<Bus, Long> {
}
