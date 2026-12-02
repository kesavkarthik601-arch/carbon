
package com.carboncredit.carbonplatform.service;

import java.util.List;
import com.carboncredit.carbonplatform.entity.CreditListing;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.carboncredit.carbonplatform.dto.CreditListingResponse;
import com.carboncredit.carbonplatform.entity.CarbonCredit;
import com.carboncredit.carbonplatform.entity.CreditListing;
import com.carboncredit.carbonplatform.entity.User;
import com.carboncredit.carbonplatform.repository.CarbonCreditRepository;
import com.carboncredit.carbonplatform.repository.CreditListingRepository;
import com.carboncredit.carbonplatform.repository.UserRepository;

@Service
public class CreditListingService {

    private final CreditListingRepository listingRepository;
    private final CarbonCreditRepository creditRepository;
    private final UserRepository userRepository;

    public CreditListingService(
            CreditListingRepository listingRepository,
            CarbonCreditRepository creditRepository,
            UserRepository userRepository) {

        this.listingRepository = listingRepository;
        this.creditRepository = creditRepository;
        this.userRepository = userRepository;
    }

    // Convert Entity into Response DTO
    private CreditListingResponse convertToResponse(CreditListing listing) {

        return new CreditListingResponse(
                listing.getId(),
                listing.getSeller().getId(),
                listing.getSeller().getFullName(),
                listing.getCarbonCredit().getId(),
                listing.getCarbonCredit().getCompany().getCompanyName(),
                listing.getQuantity(),
                listing.getAvailableQuantity(),
                listing.getPricePerCredit(),
                listing.getAvailableQuantity() * listing.getPricePerCredit(),
                listing.getStatus(),
                listing.getListedAt()
        );
    }

    // Create a new carbon credit listing
    @Transactional
    public CreditListingResponse createListing(
            Long sellerId,
            Long carbonCreditId,
            double quantity,
            double pricePerCredit) {

        User seller = userRepository.findById(sellerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Seller not found"));

        CarbonCredit credit = creditRepository.findById(carbonCreditId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Carbon credit not found"));

        if (!"SELLER".equals(seller.getRole())
                && !"BOTH".equals(seller.getRole())) {

            throw new IllegalArgumentException(
                    "Only sellers can create listings");
        }

        if (!Double.isFinite(quantity)
                || !Double.isFinite(pricePerCredit)
                || quantity <= 0
                || pricePerCredit <= 0) {

            throw new IllegalArgumentException(
                    "Quantity and price must be greater than zero");
        }

        if (quantity > credit.getCarbonCredits()) {
            throw new IllegalArgumentException(
                    "Listing quantity exceeds available carbon credits");
        }

        CreditListing listing = new CreditListing();

        listing.setSeller(seller);
        listing.setCarbonCredit(credit);
        listing.setQuantity(quantity);

        // Initially all listed credits are available
        listing.setAvailableQuantity(quantity);

        listing.setPricePerCredit(pricePerCredit);
        listing.setStatus("AVAILABLE");

        CreditListing savedListing = listingRepository.save(listing);

        return convertToResponse(savedListing);
    }

    // Get all available listings
    @Transactional(readOnly = true)
    public List<CreditListingResponse> getAvailableListings() {

        return listingRepository.findByStatus("AVAILABLE")
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get listings created by a particular seller
    @Transactional(readOnly = true)
    public List<CreditListingResponse> getSellerListings(Long sellerId) {

        return listingRepository.findBySellerId(sellerId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
}
