package com.cognizant.bookingService.repository;

import com.cognizant.bookingService.entity.ConcessionOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConcessionOrderRepository extends JpaRepository<ConcessionOrder, Integer> {
}
