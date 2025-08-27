package com.example.procurement.repository;

import com.example.procurement.domain.ContractAmendment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractAmendmentRepository extends JpaRepository<ContractAmendment, Long> {
}
