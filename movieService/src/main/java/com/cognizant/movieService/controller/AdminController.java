package com.cognizant.movieService.controller;

import com.cognizant.movieService.entity.Movie;
import com.cognizant.movieService.entity.Showtime;
import com.cognizant.movieService.repository.MovieRepository;
import com.cognizant.movieService.repository.ShowtimeRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/admin")
@Tag(name = "Admin Controller", description = "Endpoints for admin operations")
public class AdminController {
    private final MovieRepository movieRepository;
    private final ShowtimeRepository showtimeRepository;

    public AdminController(MovieRepository movieRepository, ShowtimeRepository showtimeRepository) {
        this.movieRepository = movieRepository;
        this.showtimeRepository = showtimeRepository;
    }

    @Operation(summary = "Create a new movie")
    @PostMapping("/movies")
    public ResponseEntity<Movie> createMovie(@RequestBody Movie movie) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(movieRepository.save(movie));
    }

    @Operation(summary = "Edit a movie by ID")
    @PutMapping("/movies/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Integer id, @RequestBody Movie movie) {
        return movieRepository.findById(id)
                .map(existingMovie -> {
                    movie.setMovieId(id);
                    return ResponseEntity.ok(movieRepository.save(movie));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete a movie by ID")
    @DeleteMapping("/movies/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Integer id) {
        if (movieRepository.existsById(id)) {
            movieRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(summary = "Create a showtime")
    @PostMapping("/showtimes")
    public ResponseEntity<Showtime> createShowtime(@RequestBody Showtime showtime) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(showtimeRepository.save(showtime));
    }

    @Operation(summary = "Edit a showtime by ID")
    @PutMapping("/showtimes/{id}")
    public ResponseEntity<Showtime> updateShowtime(@PathVariable Integer id, @RequestBody Showtime showtime) {
        return showtimeRepository.findById(id)
                .map(existingMovie -> {
                    showtime.setShowtimeId(id);
                    return ResponseEntity.ok(showtimeRepository.save(showtime));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete a showtime by ID")
    @DeleteMapping("/showtimes/{id}")
    public ResponseEntity<Void> deleteShowtime(@PathVariable Integer id) {
        if (showtimeRepository.existsById(id)) {
            showtimeRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
