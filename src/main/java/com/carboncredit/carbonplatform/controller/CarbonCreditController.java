
package com.carboncredit.carbonplatform.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.carboncredit.carbonplatform.entity.CarbonCredit;
import com.carboncredit.carbonplatform.service.CarbonCreditService;

@RestController
@RequestMapping("/api/carbon-credits")
public class CarbonCreditController {

    private final CarbonCreditService service;

    public CarbonCreditController(CarbonCreditService service) {
        this.service = service;
    }

    // Calculate and save carbon credits
    @PostMapping("/calculate")
    public CarbonCredit calculateCarbonCredits(
            @RequestBody CarbonCredit credit) {
        return service.calculateCarbonCredits(credit);
    }

    // Get all carbon credits
    @GetMapping
    public List<CarbonCredit> getAllCredits() {
        return service.getAllCredits();
    }

    // Get carbon credit by ID
    @GetMapping("/{id}")
    public CarbonCredit getCreditById(@PathVariable Long id) {
        return service.getCreditById(id);
    }

    // Delete carbon credit
    @DeleteMapping("/{id}")
    public String deleteCredit(@PathVariable Long id) {
        service.deleteCredit(id);
        return "Carbon credit deleted successfully";
    }
}
