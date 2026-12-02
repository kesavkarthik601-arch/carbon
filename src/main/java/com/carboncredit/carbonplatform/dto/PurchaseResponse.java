
package com.carboncredit.carbonplatform.dto;

import java.time.LocalDateTime;

public class PurchaseResponse {

    private Long purchaseId;
    private Long buyerId;
    private String buyerName;
    private Long listingId;
    private String companyName;
    private double quantity;
    private double totalPrice;
    private String status;
    private LocalDateTime purchasedAt;

    public PurchaseResponse() {
    }

    public PurchaseResponse(
            Long purchaseId,
            Long buyerId,
            String buyerName,
            Long listingId,
            String companyName,
            double quantity,
            double totalPrice,
            String status,
            LocalDateTime purchasedAt) {

        this.purchaseId = purchaseId;
        this.buyerId = buyerId;
        this.buyerName = buyerName;
        this.listingId = listingId;
        this.companyName = companyName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = status;
        this.purchasedAt = purchasedAt;
    }

    public Long getPurchaseId() {
        return purchaseId;
    }

    public Long getBuyerId() {
        return buyerId;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public Long getListingId() {
        return listingId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getPurchasedAt() {
        return purchasedAt;
    }
}
