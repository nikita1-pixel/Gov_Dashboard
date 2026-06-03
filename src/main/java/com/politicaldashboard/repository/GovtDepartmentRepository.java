package com.politicaldashboard.repository;

import com.politicaldashboard.model.GovtDepartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GovtDepartmentRepository extends JpaRepository<GovtDepartment, Long> {
    
    @Query("SELECT SUM(d.pendingApprovals) FROM GovtDepartment d")
    Integer sumTotalPendingApprovals();
}
