package com.cognizant.movieService.controller;

import com.cognizant.movieService.entity.Movie;
import com.cognizant.movieService.entity.Showtime;
import com.cognizant.movieService.repository.MovieRepository;
import com.cognizant.movieService.repository.ShowtimeRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/movies")
@Tag(name = "Movie Service", description = "Operations related to movies")

public class MovieController {

    private final MovieRepository movieRepository;
    private final ShowtimeRepository showtimeRepository;

    @Autowired
    public MovieController(MovieRepository movieRepository, ShowtimeRepository showtimeRepository) {
        this.movieRepository = movieRepository;
        this.showtimeRepository = showtimeRepository;
    }

    @Operation(summary = "Get all movies", description = "Retrieve a list of all movies")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list of movies")
    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies() {
        return ResponseEntity.ok(movieRepository.findAll());
    }

    @Operation(summary = "Get movie by ID", description = "Retrieve a movie by its ID")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved movie")
    @ApiResponse(responseCode = "404", description = "Movie not found")
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Integer id) {
        return movieRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get showtimes for a movie", description = "Retrieve showtimes for a specific movie by its ID")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved showtimes")
    @GetMapping("/{id}/showtimes")
    public ResponseEntity<List<Showtime>> getShowtimesByMovieId(@PathVariable Integer id) {
        return movieRepository.findById(id)
                .map(movie -> ResponseEntity.ok(showtimeRepository.findByMovieOrderByStartTimeAsc(movie)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get future showtimes for a movie", description = "Retrieve showtimes that are in the future for a movie by its ID")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved showtimes")
    @GetMapping("/{id}/showtimes/upcoming")
    public ResponseEntity<List<Showtime>> getUpcomingShowtimesByMovieId(@PathVariable Integer id) {
        return movieRepository.findById(id)
                .map(movie -> ResponseEntity.ok(showtimeRepository.findByMovieAndStartTimeAfterOrderByStartTimeAsc(movie, java.time.LocalDateTime.now())))
                .orElse(ResponseEntity.notFound().build());
    }

}