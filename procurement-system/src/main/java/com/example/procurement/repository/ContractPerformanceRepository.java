package com.example.procurement.repository;

import com.example.procurement.domain.ContractPerformance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractPerformanceRepository extends JpaRepository<ContractPerformance, Long> {
}
