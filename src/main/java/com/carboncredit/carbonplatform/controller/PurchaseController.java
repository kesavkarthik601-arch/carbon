
package com.carboncredit.carbonplatform.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.carboncredit.carbonplatform.dto.PurchaseResponse;
import com.carboncredit.carbonplatform.service.PurchaseService;
import com.carboncredit.carbonplatform.repository.PurchaseRepository;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

    private final PurchaseService purchaseService;
    private final PurchaseRepository purchaseRepository;

    public PurchaseController(
            PurchaseService purchaseService,
            PurchaseRepository purchaseRepository) {

        this.purchaseService = purchaseService;
        this.purchaseRepository = purchaseRepository;
    }

    // Buy carbon credits
    @PostMapping("/buy")
    public PurchaseResponse buyCredits(
            @RequestParam Long buyerId,
            @RequestParam Long listingId,
            @RequestParam double quantity) {

        return purchaseService.buyCredits(
                buyerId, listingId, quantity);
    }

    // Get buyer purchase history
    @GetMapping("/buyer/{buyerId}")
    public List<PurchaseResponse> getBuyerPurchases(
            @PathVariable Long buyerId) {

        return purchaseRepository.findByBuyerId(buyerId)
                .stream()
                .map(purchase -> new PurchaseResponse(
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
                ))
                .toList();
    }
}
