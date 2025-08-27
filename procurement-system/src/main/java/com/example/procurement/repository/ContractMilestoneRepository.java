package com.example.procurement.repository;

import com.example.procurement.domain.ContractMilestone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractMilestoneRepository extends JpaRepository<ContractMilestone, Long> {
    long countByCompleted(boolean completed);
}
