package com.example.procurement.repository;

import com.example.procurement.domain.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {
    List<Contract> findByEndDateBetween(LocalDate start, LocalDate end);
    long countByEndDateAfter(LocalDate date);
    long countByEndDateBefore(LocalDate date);
}
