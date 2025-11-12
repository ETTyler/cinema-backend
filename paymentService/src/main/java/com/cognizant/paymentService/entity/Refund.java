package com.cognizant.paymentService.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "refunds")
public class Refund {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "refund_id", nullable = false)
    private Integer refundId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment; // Reference to Payment entity

    @Column(name = "amount", nullable = false)
    private BigDecimal amount; // Amount to be refunded

    private String reason; // Reason for the refund

    private String status; // Status of the refund (e.g., PENDING, COMPLETED, FAILED)

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt; // Timestamp of when the refund was created

    // Getters and Setters
    public Integer getRefundId() {
        return refundId;
    }
    public void setRefundId(Integer refundId) {
        this.refundId = refundId;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    @Override
    public String toString() {
        return "Refund{" +
                "refundId=" + refundId +
                ", payment=" + payment +
                ", amount=" + amount +
                ", reason='" + reason + '\'' +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}