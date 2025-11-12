package com.cognizant.movieService.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "formats")

public class Format {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "format_id")
    private Integer formatId;

    @Column(name = "format_name", nullable = false, length = 50)
    private String formatName;

    public Format() {
        // Default constructor
    }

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

    @Override
    public String toString() {
        return "format{" +
                "formatId=" + formatId +
                ", formatName='" + formatName + '\'' +
                '}';
    }

}
