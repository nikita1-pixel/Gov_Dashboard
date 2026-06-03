package com.politicaldashboard.controller;

import com.politicaldashboard.model.Project;
import com.politicaldashboard.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Optional;

@Controller
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    @Autowired
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public String listProjects(Model model) {
        model.addAttribute("projects", projectService.getAllProjects());
        model.addAttribute("newProject", new Project());
        model.addAttribute("activePage", "projects");
        model.addAttribute("statuses", Project.ProjectStatus.values());
        return "projects";
    }

    @PostMapping
    public String createProject(@Valid @ModelAttribute("newProject") Project project,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            model.addAttribute("projects", projectService.getAllProjects());
            model.addAttribute("activePage", "projects");
            model.addAttribute("statuses", Project.ProjectStatus.values());
            model.addAttribute("showFormError", true);
            return "projects";
        }
        projectService.saveProject(project);
        return "redirect:/projects";
    }

    @PostMapping("/{id}/update")
    public String updateProjectBudget(@PathVariable("id") Long id,
                                      @RequestParam("status") Project.ProjectStatus status,
                                      @RequestParam("budgetSpent") BigDecimal budgetSpent) {
        Optional<Project> projectOpt = projectService.getProjectById(id);
        if (projectOpt.isPresent()) {
            Project project = projectOpt.get();
            project.setStatus(status);
            project.setBudgetSpent(budgetSpent);
            projectService.saveProject(project);
        }
        return "redirect:/projects";
    }

    @PostMapping("/{id}/delete")
    public String deleteProject(@PathVariable("id") Long id) {
        projectService.deleteProject(id);
        return "redirect:/projects";
    }
}
