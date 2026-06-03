package com.politicaldashboard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "meetings")
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Meeting title is required")
    @Column(nullable = false)
    private String title;

    @NotNull(message = "Meeting time is required")
    @Column(name = "meeting_time", nullable = false)
    private LocalDateTime meetingTime;

    @Column(columnDefinition = "TEXT")
    private String agenda;

    @NotBlank
    @Column(nullable = false)
    private String status = "SCHEDULED";

    // Constructors
    public Meeting() {}

    public Meeting(String title, LocalDateTime meetingTime, String agenda, String status) {
        this.title = title;
        this.meetingTime = meetingTime;
        this.agenda = agenda;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDateTime getMeetingTime() {
        return meetingTime;
    }

    public void setMeetingTime(LocalDateTime meetingTime) {
        this.meetingTime = meetingTime;
    }

    public String getAgenda() {
        return agenda;
    }

    public void setAgenda(String agenda) {
        this.agenda = agenda;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
