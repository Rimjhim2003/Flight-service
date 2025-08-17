package com.airline.FlightService.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airline.FlightService.model.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {
	
    List<Flight> findByDepartureAirportAndArrivalAirportAndDepartureTimeBetween(
        String departure, String arrival, LocalDateTime start, LocalDateTime end
    );
}
