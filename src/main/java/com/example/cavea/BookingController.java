package com.example.cavea;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/seats")
@CrossOrigin
public class BookingController {
    private final Map<String, Set<String>> movieBookings = new HashMap<>();
    private final int TOTAL_SEATS = 15;

    @PostMapping("/sync-prebooked/{movieId}")
    public void syncPrebooked(@PathVariable String movieId, @RequestBody List<String> ids) {
        Set<String> seats = movieBookings.computeIfAbsent(movieId, k -> new HashSet<>());
        seats.addAll(ids);

        System.out.println("SYNC EVENT: " + movieId + " now has " + seats.size() + " seats total (including pre-booked).");
    }


    @GetMapping("/status/{movieId}")
    public Set<String> getStatus(@PathVariable String movieId) {
        return movieBookings.getOrDefault(movieId, new HashSet<>());
    }

    @GetMapping("/check-status/{movieId}")
    public Map<String, Object> checkStatus(@PathVariable String movieId) {
        Set<String> seats = movieBookings.getOrDefault(movieId, new HashSet<>());
        boolean isFull = seats.size() >= TOTAL_SEATS;
        Map<String, Object> response = new HashMap<>();
        response.put("isFull", isFull);
        response.put("remaining", TOTAL_SEATS - seats.size());
        return response;
    }


    @PostMapping("/book/{movieId}")
    public Map<String, Object> bookSeat(@PathVariable String movieId, @RequestBody String seatId) {
        Set<String> seats = movieBookings.computeIfAbsent(movieId, k -> new HashSet<>());
        seats.add(seatId);


        System.out.println("Just Added: " + seatId + " | Current Booked List: " + seats);

        System.out.println("Total Seats Taken: " + seats.size());

        Map<String, Object> response = new HashMap<>();
        response.put("isFull", seats.size() >= TOTAL_SEATS);
        response.put("remaining", TOTAL_SEATS - seats.size());
        return response;
    }

}