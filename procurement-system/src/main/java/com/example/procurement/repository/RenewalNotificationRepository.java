package com.example.procurement.repository;

import com.example.procurement.domain.RenewalNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RenewalNotificationRepository extends JpaRepository<RenewalNotification, Long> {
}
