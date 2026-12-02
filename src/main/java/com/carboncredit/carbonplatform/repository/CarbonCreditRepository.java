
package com.carboncredit.carbonplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carboncredit.carbonplatform.entity.CarbonCredit;

public interface CarbonCreditRepository
        extends JpaRepository<CarbonCredit, Long> {

}
