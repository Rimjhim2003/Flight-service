package com.airline.FlightService.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.airline.FlightService.model.Booking;
import com.airline.FlightService.model.Flight;
import com.airline.FlightService.model.Seat;
import com.airline.FlightService.service.FlightService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/flights")
public class FlightController {
    @Autowired
    private FlightService flightService;

    @GetMapping("/search/round")
    public Map<String, List<Flight>> searchRound(
        @RequestParam String from, @RequestParam String to, 
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate depDate,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate retDate
    ){
        return flightService.searchRoundTrip(from, to, depDate, retDate);
    }

    @GetMapping("/search/oneway")
    public List<Flight> searchOneWay(
        @RequestParam String from, 
        @RequestParam String to,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ){
        return flightService.searchOneWay(from, to, date);
    }

    @GetMapping("/{flightId}/seats")
    public List<Seat> getSeats(@PathVariable Long flightId) {
        return flightService.getAvailableSeats(flightId);
    }

    @PostMapping("/{flightId}/book")
    public Booking book(@PathVariable Long flightId,
                        @RequestParam Long userId,
                        @RequestParam Long seatId) {
        return flightService.bookSeat(userId, flightId, seatId);
    }
}
