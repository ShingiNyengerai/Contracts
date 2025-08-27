package com.example.procurement.dto;

import java.time.LocalDate;

public class ContractMilestoneDTO {

    private Long id;
    private Long contractId;
    private String milestoneName;
    private LocalDate dueDate;
    private boolean completed;

    public ContractMilestoneDTO() {
    }

    public ContractMilestoneDTO(Long id, Long contractId, String milestoneName, LocalDate dueDate, boolean completed) {
        this.id = id;
        this.contractId = contractId;
        this.milestoneName = milestoneName;
        this.dueDate = dueDate;
        this.completed = completed;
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

    public String getMilestoneName() {
        return milestoneName;
    }

    public void setMilestoneName(String milestoneName) {
        this.milestoneName = milestoneName;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
