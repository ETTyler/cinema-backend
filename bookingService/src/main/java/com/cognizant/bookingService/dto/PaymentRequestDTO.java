// bookingService/src/main/java/com/cognizant/bookingService/dto/PaymentRequestDTO.java
package com.cognizant.bookingService.dto;

import java.math.BigDecimal;

public class PaymentRequestDTO {
    private Integer bookingId;
    private BigDecimal amount;
    private String paymentMethod;

    // Getters and setters
    public Integer getBookingId() { return bookingId; }
    public void setBookingId(Integer bookingId) { this.bookingId = bookingId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}