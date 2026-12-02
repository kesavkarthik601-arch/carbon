
package com.carboncredit.carbonplatform.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

import com.carboncredit.carbonplatform.entity.CreditListing;

public interface CreditListingRepository
        extends JpaRepository<CreditListing, Long> {

    List<CreditListing> findByStatus(String status);

    List<CreditListing> findBySellerId(Long sellerId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM CreditListing c WHERE c.id = :listingId")
    Optional<CreditListing> findByIdForUpdate(
            @Param("listingId") Long listingId);
}
