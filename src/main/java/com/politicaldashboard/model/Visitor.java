package com.politicaldashboard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "visitors")
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Visitor name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Purpose of visit is required")
    @Column(nullable = false)
    private String purpose;

    @NotNull
    @Column(name = "visit_time", nullable = false)
    private LocalDateTime visitTime = LocalDateTime.now();

    @Column(length = 50)
    private String contact;

    // Constructors
    public Visitor() {}

    public Visitor(String name, String purpose, LocalDateTime visitTime, String contact) {
        this.name = name;
        this.purpose = purpose;
        this.visitTime = visitTime;
        this.contact = contact;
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

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public LocalDateTime getVisitTime() {
        return visitTime;
    }

    public void setVisitTime(LocalDateTime visitTime) {
        this.visitTime = visitTime;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
