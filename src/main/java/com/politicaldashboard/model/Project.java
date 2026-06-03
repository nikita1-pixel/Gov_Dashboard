package com.politicaldashboard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {

    public enum ProjectStatus {
        ON_TRACK, DELAYED, COMPLETED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Project name is required")
    @Size(max = 255, message = "Project name must be less than 255 characters")
    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    @Size(max = 2000, message = "Description must be less than 2000 characters")
    private String description;

    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category must be less than 100 characters")
    @Column(nullable = false)
    private String category;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProjectStatus status = ProjectStatus.ON_TRACK;

    @NotNull(message = "Start date is required")
    @Column(name = "start_date")
    private LocalDate startDate;

    @NotNull(message = "Expected end date is required")
    @Column(name = "expected_end_date")
    private LocalDate expectedEndDate;

    @NotNull(message = "Allocated budget is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Allocated budget must be non-negative")
    @Column(name = "budget_allocated", precision = 15, scale = 2, nullable = false)
    private BigDecimal budgetAllocated;

    @NotNull(message = "Spent budget is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Spent budget must be non-negative")
    @Column(name = "budget_spent", precision = 15, scale = 2, nullable = false)
    private BigDecimal budgetSpent = BigDecimal.ZERO;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    // Constructors
    public Project() {}

    public Project(String name, String description, String category, ProjectStatus status, LocalDate startDate, LocalDate expectedEndDate, BigDecimal budgetAllocated, BigDecimal budgetSpent) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.status = status;
        this.startDate = startDate;
        this.expectedEndDate = expectedEndDate;
        this.budgetAllocated = budgetAllocated;
        this.budgetSpent = budgetSpent;
    }

    // Helper method to get budget utilization %
    public int getUtilizationPercentage() {
        if (budgetAllocated == null || budgetAllocated.compareTo(BigDecimal.ZERO) == 0) {
            return 0;
        }
        return budgetSpent.multiply(new BigDecimal(100))
                .divide(budgetAllocated, 0, java.math.RoundingMode.HALF_UP)
                .intValue();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getExpectedEndDate() {
        return expectedEndDate;
    }

    public void setExpectedEndDate(LocalDate expectedEndDate) {
        this.expectedEndDate = expectedEndDate;
    }

    public BigDecimal getBudgetAllocated() {
        return budgetAllocated;
    }

    public void setBudgetAllocated(BigDecimal budgetAllocated) {
        this.budgetAllocated = budgetAllocated;
    }

    public BigDecimal getBudgetSpent() {
        return budgetSpent;
    }

    public void setBudgetSpent(BigDecimal budgetSpent) {
        this.budgetSpent = budgetSpent;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
