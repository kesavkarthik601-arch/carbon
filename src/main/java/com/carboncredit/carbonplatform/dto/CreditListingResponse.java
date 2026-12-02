
package com.carboncredit.carbonplatform.dto;

import java.time.LocalDateTime;

public class CreditListingResponse {

    private Long listingId;
    private Long sellerId;
    private String sellerName;
    private Long carbonCreditId;
    private String companyName;

    private double quantity;
    private double availableQuantity;
    private double pricePerCredit;
    private double totalPrice;

    private String status;
    private LocalDateTime listedAt;

    public CreditListingResponse() {
    }

    public CreditListingResponse(
            Long listingId,
            Long sellerId,
            String sellerName,
            Long carbonCreditId,
            String companyName,
            double quantity,
            double availableQuantity,
            double pricePerCredit,
            double totalPrice,
            String status,
            LocalDateTime listedAt) {

        this.listingId = listingId;
        this.sellerId = sellerId;
        this.sellerName = sellerName;
        this.carbonCreditId = carbonCreditId;
        this.companyName = companyName;
        this.quantity = quantity;
        this.availableQuantity = availableQuantity;
        this.pricePerCredit = pricePerCredit;
        this.totalPrice = totalPrice;
        this.status = status;
        this.listedAt = listedAt;
    }

    public Long getListingId() {
        return listingId;
    }

    public Long getSellerId() {
        return sellerId;
    }

    public String getSellerName() {
        return sellerName;
    }

    public Long getCarbonCreditId() {
        return carbonCreditId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getAvailableQuantity() {
        return availableQuantity;
    }

    public double getPricePerCredit() {
        return pricePerCredit;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getListedAt() {
        return listedAt;
    }
}
