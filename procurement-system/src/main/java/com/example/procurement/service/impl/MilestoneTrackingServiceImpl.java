package com.example.procurement.service.impl;

import com.example.procurement.domain.Contract;
import com.example.procurement.domain.ContractMilestone;
import com.example.procurement.dto.ContractMilestoneDTO;
import com.example.procurement.mapper.ContractMilestoneMapper;
import com.example.procurement.repository.ContractMilestoneRepository;
import com.example.procurement.repository.ContractRepository;
import com.example.procurement.service.MilestoneTrackingService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MilestoneTrackingServiceImpl implements MilestoneTrackingService {

    private final ContractMilestoneRepository milestoneRepository;
    private final ContractRepository contractRepository;

    public MilestoneTrackingServiceImpl(ContractMilestoneRepository milestoneRepository, ContractRepository contractRepository) {
        this.milestoneRepository = milestoneRepository;
        this.contractRepository = contractRepository;
    }

    @Override
    public ContractMilestoneDTO createMilestone(ContractMilestoneDTO milestoneDTO) {
        Contract contract = contractRepository.findById(milestoneDTO.getContractId())
                .orElseThrow(() -> new RuntimeException("Contract not found"));
        ContractMilestone milestone = ContractMilestoneMapper.toEntity(milestoneDTO, contract);
        ContractMilestone savedMilestone = milestoneRepository.save(milestone);
        return ContractMilestoneMapper.toDTO(savedMilestone);
    }

    @Override
    public ContractMilestoneDTO getMilestoneById(Long id) {
        ContractMilestone milestone = milestoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Milestone not found"));
        return ContractMilestoneMapper.toDTO(milestone);
    }

    @Override
    public List<ContractMilestoneDTO> getAllMilestonesForContract(Long contractId) {
        return milestoneRepository.findAll().stream()
                .filter(milestone -> milestone.getContract().getId().equals(contractId))
                .map(ContractMilestoneMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ContractMilestoneDTO updateMilestone(Long id, ContractMilestoneDTO milestoneDTO) {
        ContractMilestone existingMilestone = milestoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Milestone not found"));
        Contract contract = contractRepository.findById(milestoneDTO.getContractId())
                .orElseThrow(() -> new RuntimeException("Contract not found"));

        existingMilestone.setMilestoneName(milestoneDTO.getMilestoneName());
        existingMilestone.setDueDate(milestoneDTO.getDueDate());
        existingMilestone.setCompleted(milestoneDTO.isCompleted());
        existingMilestone.setContract(contract);

        ContractMilestone updatedMilestone = milestoneRepository.save(existingMilestone);
        return ContractMilestoneMapper.toDTO(updatedMilestone);
    }

    @Override
    public void deleteMilestone(Long id) {
        milestoneRepository.deleteById(id);
    }
}
