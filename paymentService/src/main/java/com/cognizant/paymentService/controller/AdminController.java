package com.cognizant.paymentService.controller;

import com.cognizant.paymentService.entity.Payment;
import com.cognizant.paymentService.entity.Refund;
import com.cognizant.paymentService.repository.PaymentRepository;
import com.cognizant.paymentService.repository.RefundRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/api/v1/admin/payments")
@Tag(name = "Admin Controller", description = "Endpoints for managing payments")
public class AdminController {

    private final PaymentRepository paymentRepository;
    private final RefundRepository refundRepository;

    public AdminController(PaymentRepository paymentRepository, RefundRepository refundRepository) {
        this.paymentRepository = paymentRepository;
        this.refundRepository = refundRepository;
    }

    @PostMapping("/{id}/refund")
    @Operation(summary = "Refund a payment", description = "Processes a refund for a payment by ID")
    @ApiResponse(responseCode = "200", description = "Payment refunded successfully")
    public ResponseEntity<Refund> fullRefundPayment(@PathVariable Integer id, @RequestBody String reason) {
        return paymentRepository.findById(id)
                .map(payment -> {
                    Refund refund = new Refund();
                    refund.setPayment(payment);
                    refund.setAmount(payment.getAmount());
                    refund.setStatus("Refunded");
                    refund.setReason(reason);
                    refund.setCreatedAt(LocalDateTime.now());
                    refundRepository.save(refund);
                    payment.setStatus("Refunded");
                    payment.setUpdatedAt(LocalDateTime.now());
                    paymentRepository.save(payment);
                    return ResponseEntity.ok(refund);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Most recent payments", description = "Retrieves the most recent payments")
    @ApiResponse(responseCode = "200", description = "Payments retrieved successfully")
    public ResponseEntity<List<Payment>> getRecentPayments() {
        return ResponseEntity.ok(paymentRepository.findAllByOrderByCreatedAtDesc());
    }

    @GetMapping("/between")
    @Operation(summary = "Get payments between dates", description = "Retrieves payments made between two dates")
    @ApiResponse(responseCode = "200", description = "Payments retrieved successfully")
    public ResponseEntity<List<Payment>> getPaymentsBetweenDates(@RequestParam LocalDate startDate, @RequestParam LocalDate endDate) {
        LocalDateTime start = startDate.atStartOfDay();
        LocalDateTime end = endDate.atStartOfDay();
        return ResponseEntity.ok(paymentRepository.findAllByCreatedAtBetweenOrderByCreatedAtDesc(start, end));
    }


    @GetMapping("/refunds")
    @Operation(summary = "Get all refunds", description = "Retrieves all refunds")
    @ApiResponse(responseCode = "200", description = "Refunds retrieved successfully")
    public ResponseEntity<List<Refund>> getAllRefunds() {
        return ResponseEntity.ok(refundRepository.findAll());
    }

    @GetMapping("/refunds/{id}")
    @Operation(summary = "Get refund by ID", description = "Retrieves a refund by its ID")
    @ApiResponse(responseCode = "200", description = "Refund found")
    public ResponseEntity<Refund> getRefundById(@PathVariable Integer id) {
        return refundRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


}
