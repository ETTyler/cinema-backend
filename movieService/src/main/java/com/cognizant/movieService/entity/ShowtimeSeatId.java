package com.cognizant.movieService.entity;

import java.io.Serializable;
import java.util.Objects;

public class ShowtimeSeatId implements Serializable {
    private Integer showtime;
    private Integer seat;

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShowtimeSeatId that)) return false;
        return Objects.equals(showtime, that.showtime) && Objects.equals(seat, that.seat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(showtime, seat);
    }
}