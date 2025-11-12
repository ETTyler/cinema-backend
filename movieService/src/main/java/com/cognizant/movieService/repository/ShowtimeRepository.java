package com.cognizant.movieService.repository;

import com.cognizant.movieService.entity.Movie;
import com.cognizant.movieService.entity.Showtime;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ShowtimeRepository extends JpaRepository<Showtime, Integer> {
    List<Showtime> findByMovieOrderByStartTimeAsc(Movie movie);
    List<Showtime> findByMovieAndStartTimeAfterOrderByStartTimeAsc(Movie movie, LocalDateTime startTime);
}
