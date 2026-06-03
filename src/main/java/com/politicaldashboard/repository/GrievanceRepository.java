package com.politicaldashboard.repository;

import com.politicaldashboard.model.Grievance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GrievanceRepository extends JpaRepository<Grievance, Long> {
    
    long countByStatus(Grievance.Status status);
    
    long countBySeverity(Grievance.Severity severity);
    
    List<Grievance> findTop5ByOrderByCreatedAtDesc();
}
