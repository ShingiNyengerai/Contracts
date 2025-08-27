package com.example.procurement.service.impl;

import com.example.procurement.domain.Contract;
import com.example.procurement.domain.User;
import com.example.procurement.dto.ContractDTO;
import com.example.procurement.mapper.ContractMapper;
import com.example.procurement.repository.ContractRepository;
import com.example.procurement.repository.UserRepository;
import com.example.procurement.service.ContractService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final UserRepository userRepository;

    public ContractServiceImpl(ContractRepository contractRepository, UserRepository userRepository) {
        this.contractRepository = contractRepository;
        this.userRepository = userRepository;
    }

    @Override
    public ContractDTO createContract(ContractDTO contractDTO) {
        User user = userRepository.findById(contractDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Contract contract = ContractMapper.toEntity(contractDTO, user);
        Contract savedContract = contractRepository.save(contract);
        return ContractMapper.toDTO(savedContract);
    }

    @Override
    public ContractDTO getContractById(Long id) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract not found"));
        return ContractMapper.toDTO(contract);
    }

    @Override
    public List<ContractDTO> getAllContracts() {
        return contractRepository.findAll().stream()
                .map(ContractMapper::toDTO)
                .collect(java.util.stream.Collectors.toList());
    }

    @Override
    public ContractDTO updateContract(Long id, ContractDTO contractDTO) {
        Contract existingContract = contractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contract not found"));
        User user = userRepository.findById(contractDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingContract.setTitle(contractDTO.getTitle());
        existingContract.setContractNumber(contractDTO.getContractNumber());
        existingContract.setType(contractDTO.getType());
        existingContract.setUser(user);
        existingContract.setStartDate(contractDTO.getStartDate());
        existingContract.setEndDate(contractDTO.getEndDate());
        existingContract.setContractValue(contractDTO.getContractValue());

        Contract updatedContract = contractRepository.save(existingContract);
        return ContractMapper.toDTO(updatedContract);
    }

    @Override
    public void deleteContract(Long id) {
        contractRepository.deleteById(id);
    }
}
