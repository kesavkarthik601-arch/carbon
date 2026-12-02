
package com.carboncredit.carbonplatform.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carboncredit.carbonplatform.entity.Purchase;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {

    // Get all purchases made by a buyer
    List<Purchase> findByBuyerId(Long buyerId);

    // Get all purchases for a particular listing
    List<Purchase> findByListingId(Long listingId);
}
