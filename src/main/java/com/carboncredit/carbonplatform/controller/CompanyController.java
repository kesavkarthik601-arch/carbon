
package com.carboncredit.carbonplatform.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.carboncredit.carbonplatform.entity.Company;
import com.carboncredit.carbonplatform.service.CompanyService;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private final CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    // Register company
    @PostMapping
    public Company registerCompany(@RequestBody Company company) {
        return service.registerCompany(company);
    }

    // Get all companies
    @GetMapping
    public List<Company> getAllCompanies() {
        return service.getAllCompanies();
    }

    // Get company by ID
    @GetMapping("/{id}")
    public Company getCompanyById(@PathVariable Long id) {
        return service.getCompanyById(id);
    }

    // Delete company
    @DeleteMapping("/{id}")
    public String deleteCompany(@PathVariable Long id) {
        service.deleteCompany(id);
        return "Company deleted successfully";
    }
}
