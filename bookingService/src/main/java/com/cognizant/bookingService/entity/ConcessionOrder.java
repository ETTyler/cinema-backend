package com.cognizant.bookingService.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "ConcessionOrders")
public class ConcessionOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Integer orderId;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Concession concession;

    private Integer quantity;

    // getters and setters
    public Integer getOrderId() {
        return orderId;
    }
    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }
    public Booking getBooking() {
        return booking;
    }
    public void setBooking(Booking booking) {
        this.booking = booking;
    }
    public Concession getConcession() {
        return concession;
    }
    public void setConcession(Concession concession) {
        this.concession = concession;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    @Override
    public String toString() {
        return "ConcessionOrder{" +
                "orderId=" + orderId +
                ", booking=" + booking +
                ", concession=" + concession +
                ", quantity=" + quantity +
                '}';
    }
}