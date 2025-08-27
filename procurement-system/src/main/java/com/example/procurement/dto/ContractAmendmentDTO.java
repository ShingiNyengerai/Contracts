package com.example.procurement.dto;

import java.time.LocalDate;

public class ContractAmendmentDTO {

    private Long id;
    private Long contractId;
    private String amendmentDetails;
    private LocalDate effectiveDate;

    public ContractAmendmentDTO() {
    }

    public ContractAmendmentDTO(Long id, Long contractId, String amendmentDetails, LocalDate effectiveDate) {
        this.id = id;
        this.contractId = contractId;
        this.amendmentDetails = amendmentDetails;
        this.effectiveDate = effectiveDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getContractId() {
        return contractId;
    }

    public void setContractId(Long contractId) {
        this.contractId = contractId;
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
