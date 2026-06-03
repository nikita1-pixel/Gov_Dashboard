package com.politicaldashboard.repository;

import com.politicaldashboard.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    
    long countByStatus(Project.ProjectStatus status);
    
    List<Project> findTop5ByOrderByStartDateDesc();
}
