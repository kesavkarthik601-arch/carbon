
package com.carboncredit.carbonplatform.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.carboncredit.carbonplatform.entity.Company;
import com.carboncredit.carbonplatform.repository.CompanyRepository;

@Service
public class CompanyService {

    private final CompanyRepository repository;

    public CompanyService(CompanyRepository repository) {
        this.repository = repository;
    }

    // Register a new company
    public Company registerCompany(Company company) {
        return repository.save(company);
    }

    // Get all companies
    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    // Get company by ID
    public Company getCompanyById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Delete company
    public void deleteCompany(Long id) {
        repository.deleteById(id);
    }
}
