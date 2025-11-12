package com.cognizant.bookingService.controller;

import com.cognizant.bookingService.dto.BookingWithShowtimeDTO;
import com.cognizant.bookingService.dto.ShowtimeDTO;
import com.cognizant.bookingService.entity.Booking;
import com.cognizant.bookingService.repository.BookingRepository;
import com.cognizant.bookingService.service.MovieClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/admin/bookings")
@Tag(name = "Admin Controller", description = "Endpoints for admin operations")
public class AdminController {
    private final BookingRepository bookingRepository;
    private final MovieClientService movieClientService;

    public AdminController(BookingRepository bookingRepository, MovieClientService movieClientService) {
        this.bookingRepository = bookingRepository;
        this.movieClientService = movieClientService;
    }

    @Operation(summary = "Get all bookings")
    @ApiResponse(responseCode = "200", description = "Found all bookings")
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings(){
        return ResponseEntity.ok(bookingRepository.findAll());
    }

    @Operation(summary = "Get bookings by user ID")
    @ApiResponse(responseCode = "200", description = "Found bookings for user")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getBookingsByUserId(@PathVariable Integer userId) {
        List<Booking> bookings = bookingRepository.findByUser_UserId(userId);
        if (bookings.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(bookings);
    }

    @Operation(summary = "Get bookings by showtime ID")
    @ApiResponse(responseCode = "200", description = "Found bookings for showtime")
    @GetMapping("/showtime/{showtimeId}")
    public ResponseEntity<List<BookingWithShowtimeDTO>> getBookingsByShowtimeId(@PathVariable Integer showtimeId) {
        List<Booking> bookings = bookingRepository.findByShowtimeId(showtimeId);
        if (bookings.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        ShowtimeDTO showtime = movieClientService.getShowtimeById(showtimeId);
        List<BookingWithShowtimeDTO> result = bookings.stream().map(booking -> {
            BookingWithShowtimeDTO dto = new BookingWithShowtimeDTO();
            dto.setBooking(booking);
            dto.setShowtime(showtime);
            return dto;
        }).toList();
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Get booking by ID")
    @ApiResponse(responseCode = "200", description = "Found the booking")
    @ApiResponse(responseCode = "404", description = "Booking not found")
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Integer id) {
        return bookingRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
