package com.example.procurement.controller;

import com.example.procurement.domain.ContractTemplate;
import com.example.procurement.service.ContractAuthoringService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/authoring")
public class ContractAuthoringController {

    private final ContractAuthoringService contractAuthoringService;

    public ContractAuthoringController(ContractAuthoringService contractAuthoringService) {
        this.contractAuthoringService = contractAuthoringService;
    }

    @GetMapping("/templates")
    public String listTemplates(Model model) {
        model.addAttribute("templates", contractAuthoringService.getAllContractTemplates());
        return "authoring/templates";
    }

    @GetMapping("/templates/new")
    public String newTemplateForm(Model model) {
        model.addAttribute("template", new ContractTemplate());
        return "authoring/new-template";
    }

    @PostMapping("/templates")
    public String saveTemplate(@ModelAttribute ContractTemplate template) {
        contractAuthoringService.createContractTemplate(template);
        return "redirect:/authoring/templates";
    }
}
