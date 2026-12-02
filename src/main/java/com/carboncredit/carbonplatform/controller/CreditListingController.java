package com.carboncredit.carbonplatform.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.carboncredit.carbonplatform.dto.CreditListingResponse;
import com.carboncredit.carbonplatform.service.CreditListingService;

@RestController
@RequestMapping("/api/marketplace")
public class CreditListingController {

    private final CreditListingService listingService;

    public CreditListingController(CreditListingService listingService) {
        this.listingService = listingService;
    }

    @PostMapping("/list")
    public CreditListingResponse createListing(
            @RequestParam Long sellerId,
            @RequestParam Long carbonCreditId,
            @RequestParam double quantity,
            @RequestParam double pricePerCredit) {

        return listingService.createListing(
                sellerId, carbonCreditId, quantity, pricePerCredit);
    }

    @GetMapping("/listings")
    public List<CreditListingResponse> getAvailableListings() {
        return listingService.getAvailableListings();
    }

    @GetMapping("/seller/{sellerId}")
    public List<CreditListingResponse> getSellerListings(
            @PathVariable Long sellerId) {

        return listingService.getSellerListings(sellerId);
    }
}