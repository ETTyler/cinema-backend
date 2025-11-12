package com.cognizant.bookingService.dto;

public class ConcessionOrderDTO {
    private Integer concessionId;
    private Integer quantity;

    // Getters and setters
    public Integer getConcessionId() {
        return concessionId;
    }
    public void setConcessionId(Integer concessionId) {
        this.concessionId = concessionId;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    // Default constructor
    public ConcessionOrderDTO() {
        // Default constructor
    }
    // Parameterized constructor
    public ConcessionOrderDTO(Integer concessionId, Integer quantity) {
        this.concessionId = concessionId;
        this.quantity = quantity;
    }
}
