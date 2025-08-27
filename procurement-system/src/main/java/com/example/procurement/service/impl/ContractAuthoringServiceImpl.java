package com.example.procurement.service.impl;

import com.example.procurement.domain.ContractTemplate;
import com.example.procurement.repository.ContractTemplateRepository;
import com.example.procurement.service.ContractAuthoringService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContractAuthoringServiceImpl implements ContractAuthoringService {

    private final ContractTemplateRepository contractTemplateRepository;

    public ContractAuthoringServiceImpl(ContractTemplateRepository contractTemplateRepository) {
        this.contractTemplateRepository = contractTemplateRepository;
    }

    @Override
    public ContractTemplate createContractTemplate(ContractTemplate contractTemplate) {
        return contractTemplateRepository.save(contractTemplate);
    }

    @Override
    public ContractTemplate getContractTemplateById(Long id) {
        return contractTemplateRepository.findById(id).orElse(null);
    }

    @Override
    public List<ContractTemplate> getAllContractTemplates() {
        return contractTemplateRepository.findAll();
    }

    @Override
    public void deleteContractTemplate(Long id) {
        contractTemplateRepository.deleteById(id);
    }
}
