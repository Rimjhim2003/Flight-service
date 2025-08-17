package com.airline.FlightService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.airline.FlightService.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
	
}

