package com.cognizant.movieService.repository;

import com.cognizant.movieService.entity.Seat;
import com.cognizant.movieService.entity.Showtime;
import com.cognizant.movieService.entity.ShowtimeSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowtimeSeatRepository extends JpaRepository<ShowtimeSeat, Integer> {
    List<ShowtimeSeat> findByShowtime(Showtime showtime);
}
