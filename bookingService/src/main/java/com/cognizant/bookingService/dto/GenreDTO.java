package com.cognizant.bookingService.dto;

public class GenreDTO {
    private Integer genreId;
    private String genreName;

    public Integer getGenreId() {
        return genreId;
    }
    public void setGenreId(Integer genreId) {
        this.genreId = genreId;
    }
    public String getGenreName() {
        return genreName;
    }
    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }
    public GenreDTO() {
        // Default constructor
    }
    public GenreDTO(Integer genreId, String genreName) {
        this.genreId = genreId;
        this.genreName = genreName;
    }
}