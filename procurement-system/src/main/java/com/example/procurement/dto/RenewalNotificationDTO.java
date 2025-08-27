package com.example.procurement.dto;

import java.time.LocalDate;

public class RenewalNotificationDTO {

    private Long id;
    private Long contractId;
    private LocalDate notificationDate;
    private String message;
    private boolean sent;

    public RenewalNotificationDTO() {
    }

    public RenewalNotificationDTO(Long id, Long contractId, LocalDate notificationDate, String message, boolean sent) {
        this.id = id;
        this.contractId = contractId;
        this.notificationDate = notificationDate;
        this.message = message;
        this.sent = sent;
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

    public LocalDate getNotificationDate() {
        return notificationDate;
    }

    public void setNotificationDate(LocalDate notificationDate) {
        this.notificationDate = notificationDate;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSent() {
        return sent;
    }

    public void setSent(boolean sent) {
        this.sent = sent;
    }
}
