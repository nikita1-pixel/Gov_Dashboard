package com.politicaldashboard.service;

import com.politicaldashboard.model.Grievance;
import com.politicaldashboard.repository.GrievanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class GrievanceService {

    private final GrievanceRepository grievanceRepository;

    @Autowired
    public GrievanceService(GrievanceRepository grievanceRepository) {
        this.grievanceRepository = grievanceRepository;
    }

    public List<Grievance> getAllGrievances() {
        return grievanceRepository.findAll();
    }

    public Optional<Grievance> getGrievanceById(Long id) {
        return grievanceRepository.findById(id);
    }

    public Grievance saveGrievance(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    public void deleteGrievance(Long id) {
        grievanceRepository.deleteById(id);
    }

    public List<Grievance> getRecentGrievances() {
        return grievanceRepository.findTop5ByOrderByCreatedAtDesc();
    }

    public long getCountByStatus(Grievance.Status status) {
        return grievanceRepository.countByStatus(status);
    }
}
