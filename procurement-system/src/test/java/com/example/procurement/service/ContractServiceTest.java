package com.example.procurement.service;

import com.example.procurement.domain.Contract;
import com.example.procurement.domain.ContractType;
import com.example.procurement.domain.User;
import com.example.procurement.dto.ContractDTO;
import com.example.procurement.repository.ContractRepository;
import com.example.procurement.repository.UserRepository;
import com.example.procurement.service.impl.ContractServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class ContractServiceTest {

    @Mock
    private ContractRepository contractRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ContractServiceImpl contractService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateContract() {
        ContractDTO contractDTO = new ContractDTO();
        contractDTO.setTitle("Test Contract");
        contractDTO.setContractNumber("C-123");
        contractDTO.setType(ContractType.FIXED_PRICE);
        contractDTO.setUserId(1L);
        contractDTO.setStartDate(LocalDate.now());
        contractDTO.setEndDate(LocalDate.now().plusYears(1));
        contractDTO.setContractValue(10000.0);

        User user = new User();
        user.setId(1L);

        Contract contract = new Contract();
        contract.setId(1L);
        contract.setTitle(contractDTO.getTitle());
        contract.setContractNumber(contractDTO.getContractNumber());
        contract.setType(contractDTO.getType());
        contract.setUser(user);
        contract.setStartDate(contractDTO.getStartDate());
        contract.setEndDate(contractDTO.getEndDate());
        contract.setContractValue(contractDTO.getContractValue());

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(contractRepository.save(any(Contract.class))).thenReturn(contract);

        ContractDTO createdContract = contractService.createContract(contractDTO);

        assertEquals(contract.getId(), createdContract.getId());
        assertEquals(contract.getTitle(), createdContract.getTitle());
        assertEquals(contract.getContractNumber(), createdContract.getContractNumber());
        assertEquals(contract.getType(), createdContract.getType());
        assertEquals(contract.getUser().getId(), createdContract.getUserId());
        assertEquals(contract.getStartDate(), createdContract.getStartDate());
        assertEquals(contract.getEndDate(), createdContract.getEndDate());
        assertEquals(contract.getContractValue(), createdContract.getContractValue());
    }
}
