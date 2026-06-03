package com.politicaldashboard.controller;

import com.politicaldashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@Controller
public class DashboardController {

    private final DashboardService dashboardService;

    @Autowired
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/")
    public String viewDashboard(Model model) {
        Map<String, Object> metrics = dashboardService.getDashboardMetrics();
        model.addAllAttributes(metrics);
        model.addAttribute("activePage", "dashboard");
        return "dashboard";
    }

    @PostMapping("/dashboard/emergencies/trigger")
    public String triggerEmergency(@RequestParam("type") String type) {
        dashboardService.triggerEmergency(type);
        return "redirect:/";
    }

    @PostMapping("/dashboard/emergencies/{id}/resolve")
    public String resolveEmergency(@PathVariable("id") Long id) {
        dashboardService.resolveEmergency(id);
        return "redirect:/";
    }

    @PostMapping("/dashboard/departments/{id}/approve")
    public String approveDepartment(@PathVariable("id") Long id) {
        dashboardService.approveDepartmentRequest(id);
        return "redirect:/";
    }

    @PostMapping("/dashboard/departments/{id}/escalate")
    public String escalateDepartment(@PathVariable("id") Long id) {
        dashboardService.toggleDepartmentEscalation(id);
        return "redirect:/";
    }

    @PostMapping("/dashboard/meetings/add")
    public String addMeeting(@RequestParam("title") String title,
                             @RequestParam("meetingTime") String meetingTimeStr,
                             @RequestParam("agenda") String agenda) {
        java.time.LocalDateTime time = java.time.LocalDateTime.parse(meetingTimeStr);
        dashboardService.addMeeting(title, time, agenda);
        return "redirect:/";
    }

    @PostMapping("/dashboard/visitors/add")
    public String addVisitor(@RequestParam("name") String name,
                             @RequestParam("purpose") String purpose,
                             @RequestParam("contact") String contact) {
        dashboardService.addVisitor(name, purpose, contact);
        return "redirect:/";
    }

    @PostMapping("/dashboard/volunteers/add")
    public String addVolunteer(@RequestParam("name") String name,
                               @RequestParam("boothNumber") String boothNumber,
                               @RequestParam("contact") String contact) {
        dashboardService.addVolunteer(name, boothNumber, contact);
        return "redirect:/";
    }

    @PostMapping("/dashboard/tasks/assign")
    public String assignTask(@RequestParam("departmentName") String departmentName,
                             @RequestParam("taskTitle") String taskTitle,
                             @RequestParam("severity") String severity) {
        dashboardService.assignTaskToDepartment(departmentName, taskTitle, severity);
        return "redirect:/";
    }

    @PostMapping("/dashboard/grievances/escalate-quick")
    public String quickEscalateGrievance(@RequestParam("id") Long id) {
        dashboardService.quickEscalateGrievance(id);
        return "redirect:/";
    }
}
