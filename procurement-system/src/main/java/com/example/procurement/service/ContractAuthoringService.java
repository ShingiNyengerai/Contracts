package com.example.procurement.service;

import com.example.procurement.domain.ContractTemplate;
import java.util.List;

public interface ContractAuthoringService {

    ContractTemplate createContractTemplate(ContractTemplate contractTemplate);

    ContractTemplate getContractTemplateById(Long id);

    List<ContractTemplate> getAllContractTemplates();

    void deleteContractTemplate(Long id);
}
