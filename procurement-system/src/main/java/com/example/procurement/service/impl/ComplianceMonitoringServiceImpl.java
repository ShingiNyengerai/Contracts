package com.example.procurement.service.impl;

import com.example.procurement.domain.ComplianceAlert;
import com.example.procurement.repository.ComplianceAlertRepository;
import com.example.procurement.service.ComplianceMonitoringService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplianceMonitoringServiceImpl implements ComplianceMonitoringService {

    private final ComplianceAlertRepository complianceAlertRepository;

    public ComplianceMonitoringServiceImpl(ComplianceAlertRepository complianceAlertRepository) {
        this.complianceAlertRepository = complianceAlertRepository;
    }

    @Override
    public List<ComplianceAlert> getComplianceAlerts() {
        return complianceAlertRepository.findAll();
    }

    @Override
    public void checkCompliance() {
        // Implementation for checking compliance would go here
    }
}
