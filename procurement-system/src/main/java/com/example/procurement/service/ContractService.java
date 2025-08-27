package com.example.procurement.service;

import com.example.procurement.dto.ContractDTO;
import java.util.List;

public interface ContractService {

    ContractDTO createContract(ContractDTO contractDTO);

    ContractDTO getContractById(Long id);

    List<ContractDTO> getAllContracts();

    ContractDTO updateContract(Long id, ContractDTO contractDTO);

    void deleteContract(Long id);
}
