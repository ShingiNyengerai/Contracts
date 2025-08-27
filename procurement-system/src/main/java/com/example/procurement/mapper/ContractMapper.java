package com.example.procurement.mapper;

import com.example.procurement.domain.Contract;
import com.example.procurement.domain.User;
import com.example.procurement.dto.ContractDTO;

public class ContractMapper {

    public static ContractDTO toDTO(Contract contract) {
        if (contract == null) {
            return null;
        }
        return new ContractDTO(
                contract.getId(),
                contract.getTitle(),
                contract.getContractNumber(),
                contract.getType(),
                contract.getUser().getId(),
                contract.getStartDate(),
                contract.getEndDate(),
                contract.getContractValue()
        );
    }

    public static Contract toEntity(ContractDTO contractDTO, User user) {
        if (contractDTO == null) {
            return null;
        }
        Contract contract = new Contract();
        contract.setId(contractDTO.getId());
        contract.setTitle(contractDTO.getTitle());
        contract.setContractNumber(contractDTO.getContractNumber());
        contract.setType(contractDTO.getType());
        contract.setUser(user);
        contract.setStartDate(contractDTO.getStartDate());
        contract.setEndDate(contractDTO.getEndDate());
        contract.setContractValue(contractDTO.getContractValue());
        return contract;
    }
}
