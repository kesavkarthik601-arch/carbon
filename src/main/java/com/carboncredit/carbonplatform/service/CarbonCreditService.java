
package com.carboncredit.carbonplatform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.carboncredit.carbonplatform.entity.CarbonCredit;
import com.carboncredit.carbonplatform.entity.Company;
import com.carboncredit.carbonplatform.repository.CarbonCreditRepository;
import com.carboncredit.carbonplatform.repository.CompanyRepository;

@Service
public class CarbonCreditService {

    private final CarbonCreditRepository repository;
    private final CompanyRepository companyRepository;

    public CarbonCreditService(
            CarbonCreditRepository repository,
            CompanyRepository companyRepository) {

        this.repository = repository;
        this.companyRepository = companyRepository;
    }

    // Calculate carbon credits
    public CarbonCredit calculateCarbonCredits(CarbonCredit credit) {

        if (credit.getCompany() == null ||
                credit.getCompany().getId() == null) {
            throw new IllegalArgumentException(
                    "Company ID is required");
        }

        // Fetch complete company details
        Long companyId = credit.getCompany().getId();

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Company not found"));

        credit.setCompany(company);

        // Calculate emission reduction
        double reduction = credit.getBaselineEmission()
                - credit.getActualEmission();

        if (reduction < 0) {
            throw new IllegalArgumentException(
                    "Actual emission cannot exceed baseline emission");
        }

        credit.setEmissionReduction(reduction);

        // Prototype calculation
        credit.setCarbonCredits(reduction);

        return repository.save(credit);
    }

    // Get all carbon credit records
    public List<CarbonCredit> getAllCredits() {
        return repository.findAll();
    }

    // Get credit record by ID
    public CarbonCredit getCreditById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Delete credit record
    public void deleteCredit(Long id) {
        repository.deleteById(id);
    }
}
