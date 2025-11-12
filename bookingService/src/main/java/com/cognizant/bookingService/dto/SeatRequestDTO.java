package com.cognizant.bookingService.dto;

public class SeatRequestDTO {
    private Integer seatId;
    private Integer ticketTypeId;

    // Getters and setters
    public Integer getSeatId() {
        return seatId;
    }
    public void setSeatId(Integer seatId) {
        this.seatId = seatId;
    }
    public Integer getTicketTypeId() {
        return ticketTypeId;
    }
    public void setTicketTypeId(Integer ticketTypeId) {
        this.ticketTypeId = ticketTypeId;
    }
}
