package com.politicaldashboard.controller;

import com.politicaldashboard.model.Grievance;
import com.politicaldashboard.service.GrievanceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
@RequestMapping("/grievances")
public class GrievanceController {

    private final GrievanceService grievanceService;

    @Autowired
    public GrievanceController(GrievanceService grievanceService) {
        this.grievanceService = grievanceService;
    }

    @GetMapping
    public String listGrievances(Model model) {
        model.addAttribute("grievances", grievanceService.getAllGrievances());
        model.addAttribute("newGrievance", new Grievance());
        model.addAttribute("activePage", "grievances");
        model.addAttribute("categories", Grievance.Category.values());
        model.addAttribute("severities", Grievance.Severity.values());
        model.addAttribute("statuses", Grievance.Status.values());
        return "grievances";
    }

    @PostMapping
    public String createGrievance(@Valid @ModelAttribute("newGrievance") Grievance grievance,
                                  BindingResult result,
                                  Model model) {
        if (result.hasErrors()) {
            model.addAttribute("grievances", grievanceService.getAllGrievances());
            model.addAttribute("activePage", "grievances");
            model.addAttribute("categories", Grievance.Category.values());
            model.addAttribute("severities", Grievance.Severity.values());
            model.addAttribute("statuses", Grievance.Status.values());
            model.addAttribute("showFormError", true);
            return "grievances";
        }
        grievanceService.saveGrievance(grievance);
        return "redirect:/grievances";
    }

    @PostMapping("/{id}/update")
    public String updateGrievanceStatus(@PathVariable("id") Long id,
                                        @RequestParam("status") Grievance.Status status,
                                        @RequestParam("severity") Grievance.Severity severity) {
        Optional<Grievance> grievanceOpt = grievanceService.getGrievanceById(id);
        if (grievanceOpt.isPresent()) {
            Grievance grievance = grievanceOpt.get();
            grievance.setStatus(status);
            grievance.setSeverity(severity);
            grievanceService.saveGrievance(grievance);
        }
        return "redirect:/grievances";
    }

    @PostMapping("/{id}/delete")
    public String deleteGrievance(@PathVariable("id") Long id) {
        grievanceService.deleteGrievance(id);
        return "redirect:/grievances";
    }
}
