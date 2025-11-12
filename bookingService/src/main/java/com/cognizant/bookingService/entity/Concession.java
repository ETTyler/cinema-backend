package com.cognizant.bookingService.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "Concessions")
public class Concession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Integer itemId;

    private String name;
    private BigDecimal price;

    @OneToMany(mappedBy = "concession")
    private List<ConcessionOrder> concessionOrders;

    // getters and setters
    public Integer getItemId() {
        return itemId;
    }
    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
    public List<ConcessionOrder> getConcessionOrders() {
        return concessionOrders;
    }
    public void setConcessionOrders(List<ConcessionOrder> concessionOrders) {
        this.concessionOrders = concessionOrders;
    }
    @Override
    public String toString() {
        return "Concession{" +
                "itemId=" + itemId +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", concessionOrders=" + concessionOrders +
                '}';
    }
}