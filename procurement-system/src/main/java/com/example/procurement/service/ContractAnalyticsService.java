package com.example.procurement.service;

public interface ContractAnalyticsService {

    long getActiveContractsCount();

    long getExpiredContractsCount();

    double getMilestoneCompletionRate();
}
