package com.cognizant.bookingService.service;

import com.cognizant.bookingService.dto.PaymentRequestDTO;
import com.cognizant.bookingService.dto.ShowtimeDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Component
public class PaymentClientService {
    String paymentServiceUrl="http://localhost:8082/api/v1/";
    private final RestTemplate restTemplate = new RestTemplate();

    public PaymentClientService() {
    }

    public void createPayment(Integer bookingId, BigDecimal amount, String paymentMethod) {
        String url = paymentServiceUrl + "payments";
        PaymentRequestDTO paymentRequest = new PaymentRequestDTO();
        paymentRequest.setAmount(amount);
        paymentRequest.setBookingId(bookingId);
        paymentRequest.setPaymentMethod(paymentMethod);
        restTemplate.postForObject(url, paymentRequest, Void.class);
    }
}