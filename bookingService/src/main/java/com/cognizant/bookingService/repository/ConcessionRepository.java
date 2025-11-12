package com.cognizant.bookingService.repository;

import com.cognizant.bookingService.entity.Concession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConcessionRepository extends JpaRepository<Concession, Integer> {
}
