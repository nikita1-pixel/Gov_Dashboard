package com.politicaldashboard.service;

import com.politicaldashboard.model.Budget;
import com.politicaldashboard.model.Project;
import com.politicaldashboard.repository.BudgetRepository;
import com.politicaldashboard.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final BudgetRepository budgetRepository;

    @Autowired
    public ProjectService(ProjectRepository projectRepository, BudgetRepository budgetRepository) {
        this.projectRepository = projectRepository;
        this.budgetRepository = budgetRepository;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    public Project saveProject(Project project) {
        // Capture old category before save to handle change of category
        String oldCategory = null;
        if (project.getId() != null) {
            Optional<Project> oldProject = projectRepository.findById(project.getId());
            if (oldProject.isPresent()) {
                oldCategory = oldProject.get().getCategory();
            }
        }

        // Save project
        Project savedProject = projectRepository.save(project);

        // Synchronize budget categories
        syncBudgetCategory(savedProject.getCategory());
        if (oldCategory != null && !oldCategory.equalsIgnoreCase(savedProject.getCategory())) {
            syncBudgetCategory(oldCategory);
        }

        return savedProject;
    }

    public void deleteProject(Long id) {
        Optional<Project> projectOpt = projectRepository.findById(id);
        if (projectOpt.isPresent()) {
            String category = projectOpt.get().getCategory();
            projectRepository.deleteById(id);
            syncBudgetCategory(category);
        }
    }

    public List<Project> getRecentProjects() {
        return projectRepository.findTop5ByOrderByStartDateDesc();
    }

    public long getCountByStatus(Project.ProjectStatus status) {
        return projectRepository.countByStatus(status);
    }

    /**
     * Recalculates the budget totals for a category from projects and updates the budget table.
     */
    private void syncBudgetCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            return;
        }

        List<Project> projects = projectRepository.findAll();
        BigDecimal totalAllocated = BigDecimal.ZERO;
        BigDecimal totalSpent = BigDecimal.ZERO;

        for (Project p : projects) {
            if (category.equalsIgnoreCase(p.getCategory())) {
                totalAllocated = totalAllocated.add(p.getBudgetAllocated());
                totalSpent = totalSpent.add(p.getBudgetSpent());
            }
        }

        Optional<Budget> budgetOpt = budgetRepository.findByCategoryIgnoreCase(category);
        if (budgetOpt.isPresent()) {
            Budget budget = budgetOpt.get();
            budget.setTotalAllocated(totalAllocated);
            budget.setTotalSpent(totalSpent);
            budgetRepository.save(budget);
        } else {
            // Standardize category name naming formatting (e.g., capitalize first letters)
            String formattedCategory = category.substring(0, 1).toUpperCase() + category.substring(1).toLowerCase();
            Budget budget = new Budget(formattedCategory, totalAllocated, totalSpent, "2025-2026");
            budgetRepository.save(budget);
        }
    }
}
