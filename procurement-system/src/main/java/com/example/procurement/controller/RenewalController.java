package com.example.procurement.controller;

import com.example.procurement.service.RenewalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/renewals")
public class RenewalController {

    private final RenewalService renewalService;

    public RenewalController(RenewalService renewalService) {
        this.renewalService = renewalService;
    }

    @GetMapping
    public String renewalCalendar(Model model) {
        model.addAttribute("expiringContracts", renewalService.getExpiringContracts());
        return "renewals/calendar";
    }
}
