
package com.carboncredit.carbonplatform.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.carboncredit.carbonplatform.dto.PurchaseResponse;
import com.carboncredit.carbonplatform.entity.CreditListing;
import com.carboncredit.carbonplatform.entity.Purchase;
import com.carboncredit.carbonplatform.entity.User;
import com.carboncredit.carbonplatform.repository.CreditListingRepository;
import com.carboncredit.carbonplatform.repository.PurchaseRepository;
import com.carboncredit.carbonplatform.repository.UserRepository;

@Service
public class PurchaseService {

    private final PurchaseRepository purchaseRepository;
    private final CreditListingRepository listingRepository;
    private final UserRepository userRepository;

    public PurchaseService(
            PurchaseRepository purchaseRepository,
            CreditListingRepository listingRepository,
            UserRepository userRepository) {

        this.purchaseRepository = purchaseRepository;
        this.listingRepository = listingRepository;
        this.userRepository = userRepository;
    }

    // Convert Purchase Entity into safe DTO
    private PurchaseResponse convertToResponse(Purchase purchase) {

        return new PurchaseResponse(
                purchase.getId(),
                purchase.getBuyer().getId(),
                purchase.getBuyer().getFullName(),
                purchase.getListing().getId(),
                purchase.getListing().getCarbonCredit()
                        .getCompany().getCompanyName(),
                purchase.getQuantity(),
                purchase.getTotalPrice(),
                purchase.getStatus(),
                purchase.getPurchasedAt()
        );
    }

    // Purchase carbon credits
    @Transactional
    public PurchaseResponse buyCredits(
            Long buyerId,
            Long listingId,
            double quantity) {

        // Validate quantity
        if (!Double.isFinite(quantity) || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Purchase quantity must be greater than zero");
        }

        // Find buyer
        User buyer = userRepository.findById(buyerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Buyer not found"));

        // Check buyer role
        if (!buyer.getRole().equals("BUYER")
                && !buyer.getRole().equals("BOTH")) {

            throw new IllegalArgumentException(
                    "Only buyers can purchase carbon credits");
        }

        // Lock listing during purchase
        CreditListing listing = listingRepository
                .findByIdForUpdate(listingId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Listing not found"));

        // Prevent seller from buying own listing
        if (listing.getSeller().getId().equals(buyerId)) {
            throw new IllegalArgumentException(
                    "Seller cannot purchase their own listing");
        }

        // Check listing status
        if (!listing.getStatus().equals("AVAILABLE")) {
            throw new IllegalArgumentException(
                    "This listing is not available");
        }

        // Check available quantity
        if (quantity > listing.getAvailableQuantity()) {
            throw new IllegalArgumentException(
                    "Insufficient carbon credits available");
        }

        // Calculate total price
        double totalPrice = quantity * listing.getPricePerCredit();

        // Create purchase record
        Purchase purchase = new Purchase();

        purchase.setBuyer(buyer);
        purchase.setListing(listing);
        purchase.setQuantity(quantity);
        purchase.setTotalPrice(totalPrice);
        purchase.setStatus("COMPLETED");

        // Update remaining quantity
        double remainingQuantity =
                listing.getAvailableQuantity() - quantity;

        listing.setAvailableQuantity(remainingQuantity);

        // Close listing when all credits are sold
        if (remainingQuantity == 0) {
            listing.setStatus("SOLD");
        }

        // Save listing and purchase
        listingRepository.save(listing);

        Purchase savedPurchase = purchaseRepository.save(purchase);

        return convertToResponse(savedPurchase);
    }
}
