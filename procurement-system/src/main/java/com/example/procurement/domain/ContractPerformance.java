package com.example.procurement.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "contract_performances")
public class ContractPerformance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "contract_id", nullable = false)
    private Contract contract;

    @Column(nullable = false)
    private String kpi; // Key Performance Indicator

    @Column(nullable = false)
    private String metric;

    private LocalDate assessmentDate;

    public ContractPerformance() {
    }

    public ContractPerformance(Contract contract, String kpi, String metric) {
        this.contract = contract;
        this.kpi = kpi;
        this.metric = metric;
        this.assessmentDate = LocalDate.now();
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

    public String getKpi() {
        return kpi;
    }

    public void setKpi(String kpi) {
        this.kpi = kpi;
    }

    public String getMetric() {
        return metric;
    }

    public void setMetric(String metric) {
        this.metric = metric;
    }

    public LocalDate getAssessmentDate() {
        return assessmentDate;
    }

    public void setAssessmentDate(LocalDate assessmentDate) {
        this.assessmentDate = assessmentDate;
    }
}
