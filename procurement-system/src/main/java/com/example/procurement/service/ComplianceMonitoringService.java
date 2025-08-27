package com.example.procurement.service;

import com.example.procurement.domain.ComplianceAlert;
import java.util.List;

public interface ComplianceMonitoringService {

    List<ComplianceAlert> getComplianceAlerts();

    void checkCompliance();
}
