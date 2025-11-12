package com.cognizant.bookingService.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "BookingSeats")
public class BookingSeat {
    @EmbeddedId
    private BookingSeatId id;

    @JsonBackReference
    @ManyToOne
    @MapsId("bookingId")
    @JoinColumn(name = "booking_id")
    private Booking booking;

    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "ticket_type_id")
    private TicketType ticketType;

    // getters and setters
    public Integer getSeatId() {
        return id.getSeatId();
    }

    public BookingSeatId getId() {
        return id;
    }
    public void setId(BookingSeatId id) {
        this.id = id;
    }
    public Booking getBooking() {
        return booking;
    }
    public void setBooking(Booking booking) {
        this.booking = booking;
    }
    public TicketType getTicketType() {
        return ticketType;
    }
    public void setTicketType(TicketType ticketType) {
        this.ticketType = ticketType;
    }
    @Override
    public String toString() {
        return "BookingSeat{" +
                "id=" + id +
                ", booking=" + booking +
                ", seatId=" + id +
                ", ticketType=" + ticketType +
                '}';
    }
}