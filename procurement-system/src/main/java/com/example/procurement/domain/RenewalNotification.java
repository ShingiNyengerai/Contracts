package com.example.procurement.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "renewal_notifications")
public class RenewalNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "contract_id", nullable = false)
    private Contract contract;

    @Column(nullable = false)
    private LocalDate notificationDate;

    @Column(nullable = false)
    private String message;

    private boolean sent;

    public RenewalNotification() {
    }

    public RenewalNotification(Contract contract, LocalDate notificationDate, String message) {
        this.contract = contract;
        this.notificationDate = notificationDate;
        this.message = message;
        this.sent = false;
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
