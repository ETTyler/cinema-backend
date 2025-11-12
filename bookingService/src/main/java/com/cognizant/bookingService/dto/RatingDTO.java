package com.cognizant.bookingService.dto;

public class RatingDTO {
    private Integer ratingId;
    private String ratingCode;
    private String description;

    public Integer getRatingId() {
        return ratingId;
    }
    public void setRatingId(Integer ratingId) {
        this.ratingId = ratingId;
    }
    public String getRatingCode() {
        return ratingCode;
    }
    public void setRatingCode(String ratingCode) {
        this.ratingCode = ratingCode;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public RatingDTO() {
        // Default constructor
    }
    public RatingDTO(Integer ratingId, String ratingCode, String description) {
        this.ratingId = ratingId;
        this.ratingCode = ratingCode;
        this.description = description;
    }
}
