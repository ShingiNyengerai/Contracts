package com.example.procurement.service.impl;

import com.example.procurement.repository.ContractRepository;
import com.example.procurement.repository.ContractMilestoneRepository;
import com.example.procurement.service.ContractAnalyticsService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ContractAnalyticsServiceImpl implements ContractAnalyticsService {

    private final ContractRepository contractRepository;
    private final ContractMilestoneRepository milestoneRepository;

    public ContractAnalyticsServiceImpl(ContractRepository contractRepository, ContractMilestoneRepository milestoneRepository) {
        this.contractRepository = contractRepository;
        this.milestoneRepository = milestoneRepository;
    }

    @Override
    public long getActiveContractsCount() {
        return contractRepository.countByEndDateAfter(LocalDate.now());
    }

    @Override
    public long getExpiredContractsCount() {
        return contractRepository.countByEndDateBefore(LocalDate.now());
    }

    @Override
    public double getMilestoneCompletionRate() {
        long completedMilestones = milestoneRepository.countByCompleted(true);
        long totalMilestones = milestoneRepository.count();
        if (totalMilestones == 0) {
            return 0.0;
        }
        return (double) completedMilestones / totalMilestones * 100;
    }
}
