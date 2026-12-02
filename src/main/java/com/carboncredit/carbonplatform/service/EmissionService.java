
package com.carboncredit.carbonplatform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.carboncredit.carbonplatform.entity.Emission;
import com.carboncredit.carbonplatform.repository.EmissionRepository;

@Service
public class EmissionService {

    private final EmissionRepository repository;

    public EmissionService(EmissionRepository repository) {
        this.repository = repository;
    }

    // Add new emission
    public Emission addEmission(Emission emission) {
        return repository.save(emission);
    }

    // Get all emissions
    public List<Emission> getAllEmissions() {
        return repository.findAll();
    }

    // Get emission by ID
    public Emission getEmissionById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Get emissions by company ID
    public List<Emission> getEmissionsByCompanyId(Long companyId) {
        return repository.findByCompanyId(companyId);
    }

    // Delete emission
    public void deleteEmission(Long id) {
        repository.deleteById(id);
    }
}
