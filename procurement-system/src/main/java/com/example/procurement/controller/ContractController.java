package com.example.procurement.controller;

import com.example.procurement.service.ContractService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/contracts")
public class ContractController {

    private final ContractService contractService;

    public ContractController(ContractService contractService) {
        this.contractService = contractService;
    }

    @GetMapping
    public String listContracts(Model model) {
        model.addAttribute("contracts", contractService.getAllContracts());
        return "contracts/list";
    }

    @GetMapping("/{id}")
    public String viewContract(@PathVariable Long id, Model model) {
        model.addAttribute("contract", contractService.getContractById(id));
        return "contracts/view";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Add dashboard attributes here
        return "contracts/dashboard";
    }
}
