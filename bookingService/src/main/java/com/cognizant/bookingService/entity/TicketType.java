package com.cognizant.bookingService.entity;

import com.cognizant.bookingService.entity.BookingSeat;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "TicketTypes")
public class TicketType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_type_id")
    private Integer ticketTypeId;

    @Column(name = "type_name")
    private String typeName;
    private BigDecimal price;

    @JsonBackReference
    @OneToMany(mappedBy = "ticketType")
    private List<BookingSeat> bookingSeats;

    // getters and setters
    public Integer getTicketTypeId() {
        return ticketTypeId;
    }
    public void setTicketTypeId(Integer ticketTypeId) {
        this.ticketTypeId = ticketTypeId;
    }
    public String getTypeName() {
        return typeName;
    }
    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public List<BookingSeat> getBookingSeats() {
        return bookingSeats;
    }
    public void setBookingSeats(List<BookingSeat> bookingSeats) {
        this.bookingSeats = bookingSeats;
    }
    @Override
    public String toString() {
        return "TicketType{" +
                "ticketTypeId=" + ticketTypeId +
                ", typeName='" + typeName + '\'' +
                ", price=" + price +
                ", bookingSeats=" + bookingSeats +
                '}';
    }
}