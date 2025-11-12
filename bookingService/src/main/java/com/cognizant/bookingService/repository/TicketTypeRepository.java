package com.cognizant.bookingService.repository;

import com.cognizant.bookingService.entity.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketTypeRepository extends JpaRepository<TicketType, Integer> {

}