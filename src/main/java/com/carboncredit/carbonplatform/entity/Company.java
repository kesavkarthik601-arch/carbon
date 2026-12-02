
package com.carboncredit.carbonplatform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "companies")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String companyName;

    private String industry;

    private double annualEmission;

    // Default Constructor
    public Company() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public double getAnnualEmission() {
        return annualEmission;
    }

    public void setAnnualEmission(double annualEmission) {
        this.annualEmission = annualEmission;
    }
}
