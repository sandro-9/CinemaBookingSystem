package com.example.cavea.movie.repository;

import com.example.cavea.movie.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByBookedBy(String username);

    List<Seat> findByMovieTitle(String movieTitle);
}