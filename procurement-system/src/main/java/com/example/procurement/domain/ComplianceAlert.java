package com.example.procurement.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "compliance_alerts")
public class ComplianceAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contract_id", nullable = false)
    private Contract contract;

    @Column(nullable = false)
    private String alertDetails;

    @Column(nullable = false)
    private LocalDate alertDate;

    private boolean resolved;

    public ComplianceAlert() {
    }

    public ComplianceAlert(Contract contract, String alertDetails, LocalDate alertDate) {
        this.contract = contract;
        this.alertDetails = alertDetails;
        this.alertDate = alertDate;
        this.resolved = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Contract getContract() {
        return contract;
    }

    public void setContract(Contract contract) {
        this.contract = contract;
    }

    public String getAlertDetails() {
        return alertDetails;
    }

    public void setAlertDetails(String alertDetails) {
        this.alertDetails = alertDetails;
    }

    public LocalDate getAlertDate() {
        return alertDate;
    }

    public void setAlertDate(LocalDate alertDate) {
        this.alertDate = alertDate;
    }

    public boolean isResolved() {
        return resolved;
    }

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
}
