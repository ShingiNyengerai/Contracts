package com.example.procurement.service;

import com.example.procurement.dto.RenewalNotificationDTO;
import java.util.List;

public interface RenewalService {

    List<RenewalNotificationDTO> getExpiringContracts();

    void sendRenewalNotifications();
}
