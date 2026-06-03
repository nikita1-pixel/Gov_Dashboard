package com.politicaldashboard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "govt_departments")
public class GovtDepartment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Department name is required")
    @Column(nullable = false, unique = true)
    private String name;

    private String officer;

    @NotNull
    @Column(name = "pending_approvals", nullable = false)
    private Integer pendingApprovals = 0;

    @NotBlank
    @Column(nullable = false)
    private String status = "NORMAL";

    // Constructors
    public GovtDepartment() {}

    public GovtDepartment(String name, String officer, Integer pendingApprovals, String status) {
        this.name = name;
        this.officer = officer;
        this.pendingApprovals = pendingApprovals;
        this.status = status;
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

    public String getOfficer() {
        return officer;
    }

    public void setOfficer(String officer) {
        this.officer = officer;
    }

    public Integer getPendingApprovals() {
        return pendingApprovals;
    }

    public void setPendingApprovals(Integer pendingApprovals) {
        this.pendingApprovals = pendingApprovals;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
