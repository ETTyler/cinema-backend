package com.cognizant.bookingService.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private Integer bookingId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonManagedReference
    private User user;

    @Column(name = "showtime_id")
    private Integer showtimeId; // Reference to Movies service

    @Column(name = "booking_time")
    private LocalDateTime bookingTime;

    @Column(name = "total_price")
    private BigDecimal totalPrice;

    @JsonManagedReference
    @OneToMany(mappedBy = "booking")
    private List<BookingSeat> bookingSeats;

    @JsonManagedReference
    @OneToMany(mappedBy = "booking")
    private List<ConcessionOrder> concessionOrders;

    // getters and setters
    public Integer getBookingId() {
        return bookingId;
    }
    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public Integer getShowtimeId() {
        return showtimeId;
    }
    public void setShowtimeId(Integer showtimeId) {
        this.showtimeId = showtimeId;
    }
    public LocalDateTime getBookingTime() {
        return bookingTime;
    }
    public void setBookingTime(LocalDateTime bookingTime) {
        this.bookingTime = bookingTime;
    }
    public BigDecimal getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }
    public List<BookingSeat> getBookingSeats() {
        return bookingSeats;
    }
    public void setBookingSeats(List<BookingSeat> bookingSeats) {
        this.bookingSeats = bookingSeats;
    }
    public List<ConcessionOrder> getConcessionOrders() {
        return concessionOrders;
    }
    public void setConcessionOrders(List<ConcessionOrder> concessionOrders) {
        this.concessionOrders = concessionOrders;
    }
    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", user=" + user +
                ", showtimeId=" + showtimeId +
                ", bookingTime=" + bookingTime +
                ", totalPrice=" + totalPrice +
                ", bookingSeats=" + bookingSeats +
                ", concessionOrders=" + concessionOrders +
                '}';
    }
}