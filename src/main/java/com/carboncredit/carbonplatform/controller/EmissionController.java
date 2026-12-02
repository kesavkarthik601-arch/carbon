
package com.carboncredit.carbonplatform.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.carboncredit.carbonplatform.entity.Emission;
import com.carboncredit.carbonplatform.service.EmissionService;

@RestController
@RequestMapping("/api/emissions")
public class EmissionController {

    private final EmissionService service;

    public EmissionController(EmissionService service) {
        this.service = service;
    }

    // Add new emission
    @PostMapping
    public Emission addEmission(@RequestBody Emission emission) {
        return service.addEmission(emission);
    }

    // Get all emissions
    @GetMapping
    public List<Emission> getAllEmissions() {
        return service.getAllEmissions();
    }

    // Get emission by ID
    @GetMapping("/{id}")
    public Emission getEmissionById(@PathVariable Long id) {
        return service.getEmissionById(id);
    }

    // Get emissions by company ID
    @GetMapping("/company/{companyId}")
    public List<Emission> getEmissionsByCompanyId(
            @PathVariable Long companyId) {
        return service.getEmissionsByCompanyId(companyId);
    }

    // Delete emission
    @DeleteMapping("/{id}")
    public String deleteEmission(@PathVariable Long id) {
        service.deleteEmission(id);
        return "Emission deleted successfully";
    }
}
