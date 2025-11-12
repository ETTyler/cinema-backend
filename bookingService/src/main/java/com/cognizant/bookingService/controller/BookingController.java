package com.cognizant.bookingService.controller;

import com.cognizant.bookingService.dto.BookingRequestDTO;
import com.cognizant.bookingService.entity.Booking;
import com.cognizant.bookingService.repository.BookingRepository;
import com.cognizant.bookingService.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/bookings")
@Tag(name = "Booking Controller", description = "Endpoints for managing bookings")
public class BookingController {
    private final BookingRepository bookingRepository;
    private final BookingService bookingService;

    public BookingController(BookingRepository bookingRepository, BookingService bookingService) {
        this.bookingRepository = bookingRepository;
        this.bookingService = bookingService;
    }


    @Operation(summary = "Create a new booking")
    @ApiResponse(responseCode = "201", description = "Booking created successfully")
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody BookingRequestDTO bookingRequest) {
        Booking savedBooking = bookingService.createBooking(bookingRequest);
        return ResponseEntity.status(201).body(savedBooking);
    }

    @Operation(summary = "Update booking by ID")
    @ApiResponse(responseCode = "200", description = "Booking updated successfully")
    @PutMapping("/{id}")
    public ResponseEntity<Booking> updateBooking(@PathVariable Integer id, @RequestBody Booking updatedBooking) {
        return bookingRepository.findById(id)
                .map(existingBooking -> {
                    updatedBooking.setBookingId(id);
                    Booking savedBooking = bookingRepository.save(updatedBooking);
                    return ResponseEntity.ok(savedBooking);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete booking by ID")
    @ApiResponse(responseCode = "204", description = "Booking deleted successfully")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Integer id) {
        if(bookingRepository.existsById(id)) {
            bookingRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }


}
