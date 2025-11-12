package com.cognizant.bookingService.dto;

import java.util.List;

public class BookingRequestDTO {
    private Integer userId;
    private Integer showtimeId;
    private String paymentMethod;
    private List<SeatRequestDTO> seats;
    private List<ConcessionOrderDTO> concessionOrders;

    // Getters and setters
    public Integer getUserId() {
        return userId;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    public Integer getShowtimeId() {
        return showtimeId;
    }
    public void setShowtimeId(Integer showtimeId) {
        this.showtimeId = showtimeId;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    public List<SeatRequestDTO> getSeats() {
        return seats;
    }
    public void setSeats(List<SeatRequestDTO> seats) {
        this.seats = seats;
    }
    public List<ConcessionOrderDTO> getConcessionOrders() {
        return concessionOrders;
    }
    public void setConcessionOrders(List<ConcessionOrderDTO> concessionOrders) {
        this.concessionOrders = concessionOrders;
    }

    public BookingRequestDTO() {
    }
    public BookingRequestDTO(Integer userId, Integer showtimeId, List<SeatRequestDTO> seats, List<ConcessionOrderDTO> concessionOrders) {
        this.userId = userId;
        this.showtimeId = showtimeId;
        this.seats = seats;
        this.concessionOrders = concessionOrders;
    }
}

