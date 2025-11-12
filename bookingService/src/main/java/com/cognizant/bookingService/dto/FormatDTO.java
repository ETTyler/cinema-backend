package com.cognizant.bookingService.dto;

public class FormatDTO {
    private Integer formatId;
    private String formatName;

    // Getters and setters
    public Integer getFormatId() {
        return formatId;
    }

    public void setFormatId(Integer formatId) {
        this.formatId = formatId;
    }

    public String getFormatName() {
        return formatName;
    }

    public void setFormatName(String formatName) {
        this.formatName = formatName;
    }

    // Default constructor
    public FormatDTO() {
        // Default constructor
    }

    // Parameterized constructor
    public FormatDTO(Integer formatId, String formatName) {
        this.formatId = formatId;
        this.formatName = formatName;
    }
}
