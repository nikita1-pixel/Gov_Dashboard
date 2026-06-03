package com.politicaldashboard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "volunteers")
public class Volunteer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Volunteer name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Booth number assignment is required")
    @Column(name = "booth_number", nullable = false)
    private String boothNumber;

    @Column(length = 50)
    private String contact;

    // Constructors
    public Volunteer() {}

    public Volunteer(String name, String boothNumber, String contact) {
        this.name = name;
        this.boothNumber = boothNumber;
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

    public String getBoothNumber() {
        return boothNumber;
    }

    public void setBoothNumber(String boothNumber) {
        this.boothNumber = boothNumber;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
