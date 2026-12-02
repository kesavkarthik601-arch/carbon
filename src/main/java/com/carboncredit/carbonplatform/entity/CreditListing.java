
package com.carboncredit.carbonplatform.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "credit_listings")
public class CreditListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "carbon_credit_id", nullable = false)
    private CarbonCredit carbonCredit;

    @ManyToOne
    @JoinColumn(name = "seller_id", nullable = false)
    private User seller;

    @Column(nullable = false)
    private double quantity;

    @Column(nullable = false)
    private double availableQuantity;

    @Column(nullable = false)
    private double pricePerCredit;

    @Column(nullable = false)
    private String status = "AVAILABLE";

    private LocalDateTime listedAt;

    public CreditListing() {
    }

    @PrePersist
    public void onCreate() {
        listedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public CarbonCredit getCarbonCredit() {
        return carbonCredit;
    }

    public void setCarbonCredit(CarbonCredit carbonCredit) {
        this.carbonCredit = carbonCredit;
    }

    public User getSeller() {
        return seller;
    }

    public void setSeller(User seller) {
        this.seller = seller;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(double availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public double getPricePerCredit() {
        return pricePerCredit;
    }

    public void setPricePerCredit(double pricePerCredit) {
        this.pricePerCredit = pricePerCredit;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getListedAt() {
        return listedAt;
    }
}
