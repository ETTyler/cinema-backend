package com.cognizant.bookingService.dto;

import java.time.LocalDate;

public class MovieDTO {
    private Integer movieId;
    private String title;
    private String description;
    private LocalDate releaseDate;
    private Integer durationMinutes;
    private String language;
    private String subtitleLanguages;
    private String poster;
    private String trailer;
    private String director;
    private GenreDTO genre;
    private RatingDTO ageRating;

    // Getters and setters
    public Integer getMovieId() {
        return movieId;
    }
    public void setMovieId(Integer movieId) {
        this.movieId = movieId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public LocalDate getReleaseDate() {
        return releaseDate;
    }
    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }
    public Integer getDurationMinutes() {
        return durationMinutes;
    }
    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    public String getLanguage() {
        return language;
    }
    public void setLanguage(String language) {
        this.language = language;
    }
    public String getSubtitleLanguages() {
        return subtitleLanguages;
    }
    public void setSubtitleLanguages(String subtitleLanguages) {
        this.subtitleLanguages = subtitleLanguages;
    }
    public String getPoster() {
        return poster;
    }
    public void setPoster(String poster) {
        this.poster = poster;
    }
    public String getTrailer() {
        return trailer;
    }
    public void setTrailer(String trailer) {
        this.trailer = trailer;
    }
    public String getDirector() {
        return director;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public GenreDTO getGenre() {
        return genre;
    }
    public void setGenre(GenreDTO genre) {
        this.genre = genre;
    }
    public RatingDTO getAgeRating() {
        return ageRating;
    }
    public void setAgeRating(RatingDTO ageRating) {
        this.ageRating = ageRating;
    }
    // Default constructor
    public MovieDTO() {
        // Default constructor
    }
    // Parameterized constructor
    public MovieDTO(Integer movieId, String title, String description, LocalDate releaseDate, Integer durationMinutes,
                    String language, String subtitleLanguages, String poster, String trailer, String director,
                    GenreDTO genre, RatingDTO ageRating) {
        this.movieId = movieId;
        this.title = title;
        this.description = description;
        this.releaseDate = releaseDate;
        this.durationMinutes = durationMinutes;
        this.language = language;
        this.subtitleLanguages = subtitleLanguages;
        this.poster = poster;
        this.trailer = trailer;
        this.director = director;
        this.genre = genre;
        this.ageRating = ageRating;
    }
}
