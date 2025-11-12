package com.cognizant.movieService.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "movieformats")
@IdClass(MovieFormatId.class)
public class MovieFormat {
    @Id
    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @Id
    @ManyToOne
    @JoinColumn(name = "format_id")
    private Format format;

    // Getters and setters
    public Movie getMovie() {
        return movie;
    }
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
    public Format getFormat() {
        return format;
    }
    public void setFormat(Format format) {
        this.format = format;
    }
    @Override
    public String toString() {
        return "MovieFormat{" +
                "movie=" + movie +
                ", format=" + format +
                '}';
    }
}