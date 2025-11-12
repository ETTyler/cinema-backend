package com.cognizant.paymentService.repository;

import com.cognizant.paymentService.entity.Refund;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefundRepository extends JpaRepository<Refund, Integer> {

}
