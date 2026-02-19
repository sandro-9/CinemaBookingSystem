package com.example.cavea.movie.model;

import jakarta.persistence.*;

@Entity
@Table(name = "SEAT")
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatId;
    private String movieTitle;
    private boolean taken;
    private String bookedBy;

    public Seat() {}

    public Seat(String seatId, String movieTitle, boolean taken, String bookedBy) {
        this.seatId = seatId;
        this.movieTitle = movieTitle;
        this.taken = taken;
        this.bookedBy = bookedBy;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSeatId() { return seatId; }
    public void setSeatId(String seatId) { this.seatId = seatId; }

    public String getMovieTitle() { return movieTitle; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }

    public boolean isTaken() { return taken; }
    public void setTaken(boolean taken) { this.taken = taken; }

    public String getBookedBy() { return bookedBy; }
    public void setBookedBy(String bookedBy) { this.bookedBy = bookedBy; }
}