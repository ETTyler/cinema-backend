package com.cognizant.movieService.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "showtimeseats")
@IdClass(ShowtimeSeatId.class)
public class ShowtimeSeat {
    @Id
    @ManyToOne
    @JoinColumn(name = "showtime_id")
    private Showtime showtime;

    @Id
    @ManyToOne
    @JoinColumn(name = "seat_id")
    private Seat seat;

    @Column(name = "is_booked")
    private Boolean isBooked = false;

    public ShowtimeSeat() {
        // Default constructor
    }
    public ShowtimeSeat(Showtime showtime, Seat seat) {
        this.showtime = showtime;
        this.seat = seat;
        this.isBooked = true;
    }

    // Getters and setters
    public Showtime getShowtime() {
        return showtime;
    }
    public void setShowtime(Showtime showtime) {
        this.showtime = showtime;
    }
    public Seat getSeat() {
        return seat;
    }
    public void setSeat(Seat seat) {
        this.seat = seat;
    }
    public Boolean getIsBooked() {
        return isBooked;
    }
    public void setIsBooked(Boolean isBooked) {
        this.isBooked = isBooked;
    }

    @Override
    public String toString() {
        return "ShowtimeSeat{" +
                "showtime=" + showtime +
                ", seat=" + seat +
                ", isBooked=" + isBooked +
                '}';
    }
}