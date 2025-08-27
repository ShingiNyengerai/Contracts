package com.example.procurement.service;

import com.example.procurement.dto.ContractMilestoneDTO;
import java.util.List;

public interface MilestoneTrackingService {

    ContractMilestoneDTO createMilestone(ContractMilestoneDTO milestoneDTO);

    ContractMilestoneDTO getMilestoneById(Long id);

    List<ContractMilestoneDTO> getAllMilestonesForContract(Long contractId);

    ContractMilestoneDTO updateMilestone(Long id, ContractMilestoneDTO milestoneDTO);

    void deleteMilestone(Long id);
}
