
package com.carboncredit.carbonplatform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "emissions")
public class Emission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emissionSource;

    private double co2Emission;

    private int reportingYear;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    public Emission() {
    }

    public Long getId() {
        return id;
    }

    public String getEmissionSource() {
        return emissionSource;
    }

    public void setEmissionSource(String emissionSource) {
        this.emissionSource = emissionSource;
    }

    public double getCo2Emission() {
        return co2Emission;
    }

    public void setCo2Emission(double co2Emission) {
        this.co2Emission = co2Emission;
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
