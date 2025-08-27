package com.example.procurement.service.impl;

import com.example.procurement.domain.Contract;
import com.example.procurement.dto.RenewalNotificationDTO;
import com.example.procurement.mapper.RenewalNotificationMapper;
import com.example.procurement.repository.ContractRepository;
import com.example.procurement.service.RenewalService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RenewalServiceImpl implements RenewalService {

    private final ContractRepository contractRepository;

    public RenewalServiceImpl(ContractRepository contractRepository) {
        this.contractRepository = contractRepository;
    }

    @Override
    public List<RenewalNotificationDTO> getExpiringContracts() {
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysFromNow = today.plusDays(30);
        List<Contract> expiringContracts = contractRepository.findByEndDateBetween(today, thirtyDaysFromNow);
        return expiringContracts.stream()
                .map(contract -> new RenewalNotificationDTO(null, contract.getId(), today, "Contract expiring soon", false))
                .collect(Collectors.toList());
    }

    @Override
    public void sendRenewalNotifications() {
        // Implementation for sending notifications would go here
    }
}
