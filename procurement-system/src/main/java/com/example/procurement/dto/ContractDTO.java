package com.example.procurement.dto;

import com.example.procurement.domain.ContractType;
import java.time.LocalDate;

public class ContractDTO {

    private Long id;
    private String title;
    private String contractNumber;
    private ContractType type;
    private Long userId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double contractValue;

    public ContractDTO() {
    }

    public ContractDTO(Long id, String title, String contractNumber, ContractType type, Long userId, LocalDate startDate, LocalDate endDate, double contractValue) {
        this.id = id;
        this.title = title;
        this.contractNumber = contractNumber;
        this.type = type;
        this.userId = userId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.contractValue = contractValue;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public ContractType getType() {
        return type;
    }

    public void setType(ContractType type) {
        this.type = type;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public double getContractValue() {
        return contractValue;
    }

    public void setContractValue(double contractValue) {
        this.contractValue = contractValue;
    }
}
