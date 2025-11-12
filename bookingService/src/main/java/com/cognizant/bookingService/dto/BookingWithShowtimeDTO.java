package com.cognizant.bookingService.dto;

import com.cognizant.bookingService.entity.Booking;

public class BookingWithShowtimeDTO {
    private Booking booking;
    private ShowtimeDTO showtime;

    public BookingWithShowtimeDTO() {
        // Default constructor
    }
    public BookingWithShowtimeDTO(Booking booking, ShowtimeDTO showtime) {
        this.booking = booking;
        this.showtime = showtime;
    }
    public Booking getBooking() {
        return booking;
    }
    public void setBooking(Booking booking) {
        this.booking = booking;
    }
    public ShowtimeDTO getShowtime() {
        return showtime;
    }
    public void setShowtime(ShowtimeDTO showtime) {
        this.showtime = showtime;
    }
}
