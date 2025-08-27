package com.example.procurement.controller;

import com.example.procurement.dto.ContractMilestoneDTO;
import com.example.procurement.service.MilestoneTrackingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/milestones")
public class MilestoneController {

    private final MilestoneTrackingService milestoneTrackingService;

    public MilestoneController(MilestoneTrackingService milestoneTrackingService) {
        this.milestoneTrackingService = milestoneTrackingService;
    }

    @GetMapping("/contract/{contractId}")
    public String listMilestones(@PathVariable Long contractId, Model model) {
        model.addAttribute("milestones", milestoneTrackingService.getAllMilestonesForContract(contractId));
        model.addAttribute("contractId", contractId);
        return "milestones/list";
    }

    @GetMapping("/new/{contractId}")
    public String newMilestoneForm(@PathVariable Long contractId, Model model) {
        ContractMilestoneDTO milestone = new ContractMilestoneDTO();
        milestone.setContractId(contractId);
        model.addAttribute("milestone", milestone);
        return "milestones/new";
    }

    @PostMapping
    public String saveMilestone(@ModelAttribute ContractMilestoneDTO milestone) {
        milestoneTrackingService.createMilestone(milestone);
        return "redirect:/milestones/contract/" + milestone.getContractId();
    }
}
