package com.example.procurement.mapper;

import com.example.procurement.domain.Contract;
import com.example.procurement.domain.ContractMilestone;
import com.example.procurement.dto.ContractMilestoneDTO;

public class ContractMilestoneMapper {

    public static ContractMilestoneDTO toDTO(ContractMilestone milestone) {
        if (milestone == null) {
            return null;
        }
        return new ContractMilestoneDTO(
                milestone.getId(),
                milestone.getContract().getId(),
                milestone.getMilestoneName(),
                milestone.getDueDate(),
                milestone.isCompleted()
        );
    }

    public static ContractMilestone toEntity(ContractMilestoneDTO milestoneDTO, Contract contract) {
        if (milestoneDTO == null) {
            return null;
        }
        ContractMilestone milestone = new ContractMilestone();
        milestone.setId(milestoneDTO.getId());
        milestone.setContract(contract);
        milestone.setMilestoneName(milestoneDTO.getMilestoneName());
        milestone.setDueDate(milestoneDTO.getDueDate());
        milestone.setCompleted(milestoneDTO.isCompleted());
        return milestone;
    }
}
