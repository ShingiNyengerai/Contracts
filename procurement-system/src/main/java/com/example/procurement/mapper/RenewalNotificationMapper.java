package com.example.procurement.mapper;

import com.example.procurement.domain.Contract;
import com.example.procurement.domain.RenewalNotification;
import com.example.procurement.dto.RenewalNotificationDTO;

public class RenewalNotificationMapper {

    public static RenewalNotificationDTO toDTO(RenewalNotification notification) {
        if (notification == null) {
            return null;
        }
        return new RenewalNotificationDTO(
                notification.getId(),
                notification.getContract().getId(),
                notification.getNotificationDate(),
                notification.getMessage(),
                notification.isSent()
        );
    }

    public static RenewalNotification toEntity(RenewalNotificationDTO notificationDTO, Contract contract) {
        if (notificationDTO == null) {
            return null;
        }
        RenewalNotification notification = new RenewalNotification();
        notification.setId(notificationDTO.getId());
        notification.setContract(contract);
        notification.setNotificationDate(notificationDTO.getNotificationDate());
        notification.setMessage(notificationDTO.getMessage());
        notification.setSent(notificationDTO.isSent());
        return notification;
    }
}
