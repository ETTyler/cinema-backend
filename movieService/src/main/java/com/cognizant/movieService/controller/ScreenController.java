package com.cognizant.movieService.controller;


import com.cognizant.movieService.entity.Seat;
import com.cognizant.movieService.entity.Showtime;
import com.cognizant.movieService.entity.ShowtimeSeat;
import com.cognizant.movieService.repository.ScreenRepository;
import com.cognizant.movieService.repository.SeatRepository;
import com.cognizant.movieService.repository.ShowtimeRepository;
import com.cognizant.movieService.repository.ShowtimeSeatRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/screens")
@Tag(name = "Screen Controller", description = "Endpoints for managing screens")
public class ScreenController {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;
    private final ShowtimeSeatRepository showtimeSeatRepository;
    private final ShowtimeRepository showtimeRepository;

    @Autowired
    public ScreenController(SeatRepository seatRepository, ScreenRepository screenRepository,
                            ShowtimeSeatRepository showtimeSeatRepository, ShowtimeRepository showtimeRepository) {
        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
        this.showtimeSeatRepository = showtimeSeatRepository;
        this.showtimeRepository = showtimeRepository;
    }

    @Operation(summary = "Get all seats in a screen")
    @ApiResponse(responseCode = "200", description = "Found all seats")
    @GetMapping("/{id}/seats")
    public ResponseEntity<List<Seat>> getAllSeatsInScreen(@PathVariable Integer id) {
        return screenRepository.findById(id)
                .map(screen -> ResponseEntity.ok(seatRepository.findByScreen(screen)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get showtime by ID")
    @ApiResponse(responseCode = "200", description = "Found showtime by ID")
    @GetMapping("/showtime/{id}")
    public ResponseEntity<Showtime> getShowtimeById(@PathVariable Integer id) {
        return showtimeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get seats by showtime")
    @ApiResponse(responseCode = "200", description = "Found seats by showtime")
    @GetMapping("/showtime/{id}/seats")
    public ResponseEntity<List<ShowtimeSeat>> getSeatsByShowtime(@PathVariable Integer id) {
        return showtimeRepository.findById(id)
                .map(showtime -> ResponseEntity.ok(showtimeSeatRepository.findByShowtime(showtime)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Add a seat to a showtime for a booking")
    @ApiResponse(responseCode = "201", description = "Seat added to showtime")
    @PostMapping("/showtime/{showtimeId}/seats")
    public ResponseEntity<ShowtimeSeat> addSeatToShowtime(@PathVariable Integer showtimeId, @RequestBody Integer seatId) {
        return showtimeRepository.findById(showtimeId)
                .map(showtime -> {
                    Seat seat = seatRepository.findById(seatId)
                            .orElseThrow(() -> new RuntimeException("Seat not found with ID: " + seatId));
                    ShowtimeSeat showtimeSeat = new ShowtimeSeat(showtime, seat);
                    return ResponseEntity.status(201).body(showtimeSeatRepository.save(showtimeSeat));
                })
                .orElse(ResponseEntity.notFound().build());
    }

}
