package com.cognizant.bookingService.dto;

public class ScreenDTO {
    private Integer screenId;
    private Integer number;
    private Integer totalSeats;
    private String format;

    // Getters and setters
    public Integer getScreenId() { return screenId; }
    public void setScreenId(Integer screenId) { this.screenId = screenId; }
    public Integer getNumber() { return number; }
    public void setNumber(Integer number) { this.number = number; }
    public Integer getTotalSeats() { return totalSeats; }
    public void setTotalSeats(Integer totalSeats) { this.totalSeats = totalSeats; }
    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    // Default constructor
    public ScreenDTO() {
        // Default constructor
    }
    // Parameterized constructor
    public ScreenDTO(Integer screenId, Integer number, Integer totalSeats, String format) {
        this.screenId = screenId;
        this.number = number;
        this.totalSeats = totalSeats;
        this.format = format;
    }
}