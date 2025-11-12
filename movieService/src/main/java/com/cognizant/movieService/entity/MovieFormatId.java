package com.cognizant.movieService.entity;

import java.io.Serializable;
import java.util.Objects;

public class MovieFormatId implements Serializable {
    private Integer movie;
    private Integer format;

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MovieFormatId that)) return false;
        return Objects.equals(movie, that.movie) && Objects.equals(format, that.format);
    }

    @Override
    public int hashCode() {
        return Objects.hash(movie, format);
    }
}