package com.cognizant.movieService.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ratings")
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rating_id")
    private Integer ratingId;

    @Column(name = "rating_code", nullable = false)
    private String ratingCode;

    @Column(name = "description")
    private String description;

    // Getters and setters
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

    @Override
    public String toString() {
        return "Rating{" +
                "ratingId=" + ratingId +
                ", ratingCode='" + ratingCode + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}