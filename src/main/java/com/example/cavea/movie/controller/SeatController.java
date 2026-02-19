package com.example.cavea.movie.controller;

import org.springframework.http.ResponseEntity;
import com.example.cavea.movie.model.Seat;
import com.example.cavea.movie.repository.SeatRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
public class SeatController {

    @Autowired
    private SeatRepository seatRepository;

    @GetMapping("/all")
    public List<Seat> getAllBookedSeats(@RequestParam String movieTitle) {
        return seatRepository.findByMovieTitle(movieTitle);
    }

    @PostMapping("/book")
    public ResponseEntity<String> bookSeat(
            @RequestParam String seatId,
            @RequestParam String movieTitle,
            HttpSession session) {

        String username = (String) session.getAttribute("loggedInUser");

        if (username == null) {
            System.out.println("DEBUG: Session check failed. 'loggedInUser' is null.");
            return ResponseEntity.status(401).body("Locked: No user found in session.");
        }

        Seat seat = new Seat();
        seat.setSeatId(seatId);
        seat.setMovieTitle(movieTitle);
        seat.setTaken(true);
        seat.setBookedBy(username);

        seatRepository.save(seat);
        System.out.println("DEBUG: " + username + " successfully booked " + seatId);
        return ResponseEntity.ok("Confirmed");
    }

    @GetMapping("/my-bookings")
    public List<Seat> getMyBookings(HttpSession session) {
        String username = (String) session.getAttribute("loggedInUser");

        if (username == null) {
            return null;
        }

        return seatRepository.findByBookedBy(username);
    }
}