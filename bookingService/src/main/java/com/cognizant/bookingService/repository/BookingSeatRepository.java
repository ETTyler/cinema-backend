package com.cognizant.bookingService.repository;

import com.cognizant.bookingService.entity.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Integer> {
    // Additional query methods can be defined here if needed
}
