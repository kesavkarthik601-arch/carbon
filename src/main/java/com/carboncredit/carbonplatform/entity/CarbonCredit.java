
package com.carboncredit.carbonplatform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "carbon_credits")
public class CarbonCredit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double baselineEmission;

    private double actualEmission;

    private double emissionReduction;

    private double carbonCredits;

    private int reportingYear;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    public CarbonCredit() {
    }

    public Long getId() {
        return id;
    }

    public double getBaselineEmission() {
        return baselineEmission;
    }

    public void setBaselineEmission(double baselineEmission) {
        this.baselineEmission = baselineEmission;
    }

    public double getActualEmission() {
        return actualEmission;
    }

    public void setActualEmission(double actualEmission) {
        this.actualEmission = actualEmission;
    }

    public double getEmissionReduction() {
        return emissionReduction;
    }

    public void setEmissionReduction(double emissionReduction) {
        this.emissionReduction = emissionReduction;
    }

    public double getCarbonCredits() {
        return carbonCredits;
    }

    public void setCarbonCredits(double carbonCredits) {
        this.carbonCredits = carbonCredits;
    }

    public int getReportingYear() {
        return reportingYear;
    }

    public void setReportingYear(int reportingYear) {
        this.reportingYear = reportingYear;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}
