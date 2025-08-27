package com.example.procurement.repository;

import com.example.procurement.domain.ComplianceAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceAlertRepository extends JpaRepository<ComplianceAlert, Long> {
}
