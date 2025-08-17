package com.airline.FlightService.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airline.FlightService.model.Booking;
import com.airline.FlightService.model.Flight;
import com.airline.FlightService.model.Seat;
import com.airline.FlightService.repositories.BookingRepository;
import com.airline.FlightService.repositories.FlightRepository;
import com.airline.FlightService.repositories.SeatRepository;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepo;

    @Autowired
    private SeatRepository seatRepo;

    @Autowired
    private BookingRepository bookingRepo;

    // Search one-way flights
    public List<Flight> searchOneWay(String from, String to, LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.atTime(23,59,59);
        return flightRepo.findByDepartureAirportAndArrivalAirportAndDepartureTimeBetween(from, to, start, end);
    }

    // Search round trip
    public Map<String, List<Flight>> searchRoundTrip(String from, String to, LocalDate depDate, LocalDate retDate) {
        Map<String, List<Flight>> result = new HashMap<>();
        result.put("departure", searchOneWay(from, to, depDate));
        result.put("return", searchOneWay(to, from, retDate));
        return result;
    }

    // Get available seats
    public List<Seat> getAvailableSeats(Long flightId) {
        return seatRepo.findByFlightIdAndIsBookedFalse(flightId);
    }

    // Book a seat
    public Booking bookSeat(Long userId, Long flightId, Long seatId) {
        Seat seat = seatRepo.findById(seatId).orElseThrow();
        if(seat.isBooked()) throw new RuntimeException("Seat already booked");

        seat.setBooked(true);
        seatRepo.save(seat);

        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setFlight(seat.getFlight());
        booking.setSeat(seat);
        booking.setStatus("CONFIRMED");
        booking.setBookingDate(LocalDateTime.now());

        return bookingRepo.save(booking);
    }
}

