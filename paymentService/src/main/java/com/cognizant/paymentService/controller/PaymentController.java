package com.cognizant.paymentService.controller;

import com.cognizant.paymentService.dto.PaymentRequestDTO;
import com.cognizant.paymentService.entity.Payment;
import com.cognizant.paymentService.repository.PaymentRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Random;


@RestController
@RequestMapping("/api/v1/payments")
@Tag(name = "Payment Controller", description = "Endpoints for managing payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;
    Random random = new Random();

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @PostMapping
    @Operation(summary = "Process a payment", description = "Processes a payment for a booking")
    @ApiResponse(responseCode = "201", description = "Payment created successfully")
    public ResponseEntity<Payment> createPayment(@RequestBody PaymentRequestDTO paymentRequest) {
        Payment payment = new Payment();
        payment.setBookingId(paymentRequest.getBookingId());
        payment.setAmount(paymentRequest.getAmount());
        payment.setPaymentMethod(paymentRequest.getPaymentMethod());
        payment.setStatus("Completed");
        payment.setTransactionId(String.valueOf(random.nextInt(100000, 999999)));
        payment.setCreatedAt(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentRepository.save(payment));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get payment by ID", description = "Retrieves a payment by its ID")
    @ApiResponse(responseCode = "200", description = "Payment found")
    @ApiResponse(responseCode = "404", description = "Payment not found")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Integer id) {
        return paymentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
