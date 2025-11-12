package com.cognizant.movieService.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seat_id")
    private Integer seatId;

    @ManyToOne
    @JoinColumn(name = "screen_id")
    private Screen screen;

    @Column(name = "row_label", columnDefinition = "char(1) default ''")
    private String rowLabel;

    @Column(name = "seat_number")
    private Integer seatNumber;

    @Column(name = "is_accessible")
    private Boolean isAccessible;

    @Column(name = "is_priority")
    private Boolean isPriority;

    // Getters and setters
    public Integer getSeatId() {
        return seatId;
    }
    public void setSeatId(Integer seatId) {
        this.seatId = seatId;
    }
    public Screen getScreen() {
        return screen;
    }
    public void setScreen(Screen screen) {
        this.screen = screen;
    }
    public String getRowLabel() {
        return rowLabel;
    }
    public void setRowLabel(String rowLabel) {
        this.rowLabel = rowLabel;
    }
    public Integer getSeatNumber() {
        return seatNumber;
    }
    public void setSeatNumber(Integer seatNumber) {
        this.seatNumber = seatNumber;
    }
    public Boolean getIsAccessible() {
        return isAccessible;
    }
    public void setIsAccessible(Boolean isAccessible) {
        this.isAccessible = isAccessible;
    }
    public Boolean getIsPriority() {
        return isPriority;
    }
    public void setIsPriority(Boolean isPriority) {
        this.isPriority = isPriority;
    }

    @Override
    public String toString() {
        return "Seat{" +
                "seatId=" + seatId +
                ", screen=" + screen +
                ", rowLabel='" + rowLabel + '\'' +
                ", seatNumber=" + seatNumber +
                ", isAccessible=" + isAccessible +
                ", isPriority=" + isPriority +
                '}';
    }
}