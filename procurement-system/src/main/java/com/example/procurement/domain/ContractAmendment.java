package com.example.procurement.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "contract_amendments")
public class ContractAmendment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contract_id", nullable = false)
    private Contract contract;

    @Column(nullable = false)
    private String amendmentDetails;

    @Column(nullable = false)
    private LocalDate effectiveDate;

    public ContractAmendment() {
    }

    public ContractAmendment(Contract contract, String amendmentDetails, LocalDate effectiveDate) {
        this.contract = contract;
        this.amendmentDetails = amendmentDetails;
        this.effectiveDate = effectiveDate;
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

    public String getAmendmentDetails() {
        return amendmentDetails;
    }

    public void setAmendmentDetails(String amendmentDetails) {
        this.amendmentDetails = amendmentDetails;
    }

    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
}
