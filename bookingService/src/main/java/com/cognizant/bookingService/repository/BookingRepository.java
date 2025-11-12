package com.cognizant.bookingService.repository;

import com.cognizant.bookingService.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    List<Booking> findByUser_UserId(Integer userId);
    List<Booking> findByShowtimeId(Integer showtimeId);
}
