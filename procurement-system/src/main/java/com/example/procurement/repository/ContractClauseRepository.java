package com.example.procurement.repository;

import com.example.procurement.domain.ContractClause;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractClauseRepository extends JpaRepository<ContractClause, Long> {
}
