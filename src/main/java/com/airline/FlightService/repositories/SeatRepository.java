package com.airline.FlightService.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airline.FlightService.model.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long>{
	
    List<Seat> findByFlightIdAndIsBookedFalse(Long flightId);
} 
