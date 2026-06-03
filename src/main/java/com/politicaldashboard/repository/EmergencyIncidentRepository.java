package com.politicaldashboard.repository;

import com.politicaldashboard.model.EmergencyIncident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmergencyIncidentRepository extends JpaRepository<EmergencyIncident, Long> {
    
    long countByStatus(String status);
    
    List<EmergencyIncident> findTop5ByOrderByReportedAtDesc();
}
