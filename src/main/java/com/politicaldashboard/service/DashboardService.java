package com.politicaldashboard.service;

import com.politicaldashboard.model.*;
import com.politicaldashboard.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final GrievanceRepository grievanceRepository;
    private final ProjectRepository projectRepository;
    private final BudgetRepository budgetRepository;
    
    // New Repositories injected
    private final MeetingRepository meetingRepository;
    private final VisitorRepository visitorRepository;
    private final GovtDepartmentRepository govtDepartmentRepository;
    private final VolunteerRepository volunteerRepository;
    private final EmergencyIncidentRepository emergencyIncidentRepository;

    @Autowired
    public DashboardService(GrievanceRepository grievanceRepository,
                            ProjectRepository projectRepository,
                            BudgetRepository budgetRepository,
                            MeetingRepository meetingRepository,
                            VisitorRepository visitorRepository,
                            GovtDepartmentRepository govtDepartmentRepository,
                            VolunteerRepository volunteerRepository,
                            EmergencyIncidentRepository emergencyIncidentRepository) {
        this.grievanceRepository = grievanceRepository;
        this.projectRepository = projectRepository;
        this.budgetRepository = budgetRepository;
        this.meetingRepository = meetingRepository;
        this.visitorRepository = visitorRepository;
        this.govtDepartmentRepository = govtDepartmentRepository;
        this.volunteerRepository = volunteerRepository;
        this.emergencyIncidentRepository = emergencyIncidentRepository;
    }

    public Map<String, Object> getDashboardMetrics() {
        Map<String, Object> metrics = new HashMap<>();

        // Grievance Counts
        long pendingGrievances = grievanceRepository.countByStatus(Grievance.Status.PENDING);
        long inProgressGrievances = grievanceRepository.countByStatus(Grievance.Status.IN_PROGRESS);
        long resolvedGrievances = grievanceRepository.countByStatus(Grievance.Status.RESOLVED);
        long rejectedGrievances = grievanceRepository.countByStatus(Grievance.Status.REJECTED);
        long totalGrievances = grievanceRepository.count();

        metrics.put("pendingGrievancesCount", pendingGrievances);
        metrics.put("inProgressGrievancesCount", inProgressGrievances);
        metrics.put("resolvedGrievancesCount", resolvedGrievances);
        metrics.put("rejectedGrievancesCount", rejectedGrievances);
        metrics.put("totalGrievancesCount", totalGrievances);

        // Project Counts
        long onTrackProjects = projectRepository.countByStatus(Project.ProjectStatus.ON_TRACK);
        long delayedProjects = projectRepository.countByStatus(Project.ProjectStatus.DELAYED);
        long completedProjects = projectRepository.countByStatus(Project.ProjectStatus.COMPLETED);
        long totalProjects = projectRepository.count();

        metrics.put("onTrackProjectsCount", onTrackProjects);
        metrics.put("delayedProjectsCount", delayedProjects);
        metrics.put("completedProjectsCount", completedProjects);
        metrics.put("totalProjectsCount", totalProjects);

        // Budget Metrics
        BigDecimal totalAllocated = budgetRepository.sumTotalAllocated();
        BigDecimal totalSpent = budgetRepository.sumTotalSpent();

        if (totalAllocated == null) totalAllocated = BigDecimal.ZERO;
        if (totalSpent == null) totalSpent = BigDecimal.ZERO;

        int overallUtilization = 0;
        if (totalAllocated.compareTo(BigDecimal.ZERO) > 0) {
            overallUtilization = totalSpent.multiply(new BigDecimal(100))
                    .divide(totalAllocated, 0, RoundingMode.HALF_UP)
                    .intValue();
        }

        metrics.put("totalBudgetAllocated", totalAllocated);
        metrics.put("totalBudgetSpent", totalSpent);
        metrics.put("overallFundUtilizationPercent", overallUtilization);

        // --- NEW METRICS FOR EXPANDED WIREFRAME ---
        
        // 1. Govt. Coordination Approvals count
        Integer pendingApprovals = govtDepartmentRepository.sumTotalPendingApprovals();
        if (pendingApprovals == null) pendingApprovals = 0;
        metrics.put("pendingApprovalsCount", pendingApprovals);
        
        List<GovtDepartment> departments = govtDepartmentRepository.findAll();
        metrics.put("govtDepartments", departments);

        // 2. Daily Office: Meetings and Visitors
        List<Meeting> meetings = meetingRepository.findAll(); // Small dataset, safe to find all
        List<Visitor> visitors = visitorRepository.findTop5ByOrderByVisitTimeDesc();
        metrics.put("meetings", meetings);
        metrics.put("visitors", visitors);

        // 3. Political Outreach: Volunteers
        long totalVolunteers = volunteerRepository.count();
        List<Volunteer> volunteers = volunteerRepository.findAll();
        metrics.put("totalVolunteers", totalVolunteers);
        metrics.put("volunteers", volunteers);

        // 4. Emergency Incidents
        long activeEmergencies = emergencyIncidentRepository.countByStatus("ACTIVE");
        List<EmergencyIncident> activeIncidents = emergencyIncidentRepository.findTop5ByOrderByReportedAtDesc();
        metrics.put("activeEmergenciesCount", activeEmergencies);
        metrics.put("emergencyIncidents", activeIncidents);

        // 5. Media Sentiment & Trends (Seed dynamic averages matching wireframe layout)
        metrics.put("publicSentiment", "+8");
        metrics.put("positiveSentimentPercent", 68);
        metrics.put("negativeSentimentPercent", 32);
        metrics.put("newsMentionsCount", 24);
        metrics.put("viralIssuesCount", 3);

        List<Grievance> recentGrievances = grievanceRepository.findTop5ByOrderByCreatedAtDesc();
        List<Project> recentProjects = projectRepository.findTop5ByOrderByStartDateDesc();
        List<Budget> budgets = budgetRepository.findAll();
        List<Grievance> allGrievances = grievanceRepository.findAll();

        metrics.put("recentGrievances", recentGrievances);
        metrics.put("recentProjects", recentProjects);
        metrics.put("categoryBudgets", budgets);
        metrics.put("allGrievances", allGrievances);

        return metrics;
    }

    public void triggerEmergency(String type) {
        String location;
        switch (type.toUpperCase()) {
            case "FLOOD" -> location = "Subway crossing near Sector 4 (Severe waterlogging)";
            case "FIRE" -> location = "Sanitation recycling dumpyard in Ward 7";
            case "ACCIDENT" -> location = "Market Road main intersection";
            case "CIVIC RIOT", "RIOT" -> location = "Civic square assembly point";
            default -> location = "Ward 12 General Area";
        }
        EmergencyIncident incident = new EmergencyIncident(type.toUpperCase(), location, "ACTIVE", java.time.LocalDateTime.now());
        emergencyIncidentRepository.save(incident);
    }

    public void resolveEmergency(Long id) {
        emergencyIncidentRepository.findById(id).ifPresent(incident -> {
            incident.setStatus("RESOLVED");
            emergencyIncidentRepository.save(incident);
        });
    }

    public void approveDepartmentRequest(Long id) {
        govtDepartmentRepository.findById(id).ifPresent(dept -> {
            int pending = dept.getPendingApprovals();
            if (pending > 0) {
                dept.setPendingApprovals(pending - 1);
                if (pending - 1 == 0) {
                    dept.setStatus("NORMAL");
                }
                govtDepartmentRepository.save(dept);
            }
        });
    }

    public void toggleDepartmentEscalation(Long id) {
        govtDepartmentRepository.findById(id).ifPresent(dept -> {
            if ("ESCALATED".equals(dept.getStatus())) {
                dept.setStatus("NORMAL");
            } else {
                dept.setStatus("ESCALATED");
            }
            govtDepartmentRepository.save(dept);
        });
    }

    public void addMeeting(String title, java.time.LocalDateTime time, String agenda) {
        Meeting meeting = new Meeting(title, time, agenda, "SCHEDULED");
        meetingRepository.save(meeting);
    }

    public void addVisitor(String name, String purpose, String contact) {
        Visitor visitor = new Visitor(name, purpose, java.time.LocalDateTime.now(), contact);
        visitorRepository.save(visitor);
    }

    public void addVolunteer(String name, String boothNumber, String contact) {
        Volunteer volunteer = new Volunteer(name, boothNumber, contact);
        volunteerRepository.save(volunteer);
    }

    public void assignTaskToDepartment(String deptName, String taskTitle, String severityStr) {
        Grievance.Category category;
        switch (deptName.trim().toUpperCase()) {
            case "PWD" -> category = Grievance.Category.ROADS;
            case "WATER DEPT." -> category = Grievance.Category.WATER;
            case "ELECTRICITY" -> category = Grievance.Category.ELECTRICITY;
            case "HEALTH DEPT." -> category = Grievance.Category.GARBAGE;
            case "POLICE" -> category = Grievance.Category.WOMEN_SAFETY;
            default -> category = Grievance.Category.OTHER;
        }

        Grievance.Severity severity;
        try {
            severity = Grievance.Severity.valueOf(severityStr.toUpperCase());
        } catch (Exception e) {
            severity = Grievance.Severity.MEDIUM;
        }

        Grievance grievance = new Grievance(
            "Task: " + taskTitle,
            "Assigned task to " + deptName + " via dashboard.",
            deptName + " Department Office",
            "18.5204, 73.8567",
            category,
            severity,
            Grievance.Status.PENDING
        );
        grievanceRepository.save(grievance);
    }

    public void quickEscalateGrievance(Long id) {
        grievanceRepository.findById(id).ifPresent(g -> {
            g.setStatus(Grievance.Status.IN_PROGRESS);
            g.setSeverity(Grievance.Severity.HIGH);
            grievanceRepository.save(g);
        });
    }
}
