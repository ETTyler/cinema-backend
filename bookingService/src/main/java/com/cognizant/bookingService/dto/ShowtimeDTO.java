package com.cognizant.bookingService.dto;

import jakarta.persistence.*;

import java.util.Date;

public class ShowtimeDTO {

    private Integer showtimeId;

    private MovieDTO movie;

    private ScreenDTO screen;

    private Date startTime;

    private FormatDTO format;

    // Getters and setters
    public Integer getShowtimeId() {
        return showtimeId;
    }
    public void setShowtimeId(Integer showtimeId) {
        this.showtimeId = showtimeId;
    }
    public MovieDTO getMovie() {
        return movie;
    }
    public void setMovie(MovieDTO movie) {
        this.movie = movie;
    }
    public ScreenDTO getScreen() {
        return screen;
    }
    public void setScreen(ScreenDTO screen) {
        this.screen = screen;
    }
    public Date getStartTime() {
        return startTime;
    }
    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }
    public FormatDTO getFormat() {
        return format;
    }
    public void setFormat(FormatDTO format) {
        this.format = format;
    }
    // Default constructor
    public ShowtimeDTO() {
        // Default constructor
    }
    // Parameterized constructor
    public ShowtimeDTO(Integer showtimeId, MovieDTO movie, ScreenDTO screen, Date startTime, FormatDTO format) {
        this.showtimeId = showtimeId;
        this.movie = movie;
        this.screen = screen;
        this.startTime = startTime;
        this.format = format;
    }
}
