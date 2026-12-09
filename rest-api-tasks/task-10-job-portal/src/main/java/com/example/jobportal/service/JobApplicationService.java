package com.example.jobportal.service;

import com.example.jobportal.exception.*;
import com.example.jobportal.model.JobApplication;
import com.example.jobportal.repository.JobApplicationRepository;
import com.example.jobportal.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public JobApplication create(JobApplication entity) {
        entity.setApplicationId(null);
        if (entity.getApplicationStatus() == null || entity.getApplicationStatus().isBlank()) {
            entity.setApplicationStatus("SUBMITTED");
        }
        return repository.save(entity);
    }

    public List<JobApplication> getAll() {
        return repository.findAll();
    }

    public JobApplication getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("JobApplication not found with id: " + id));
    }

    public JobApplication update(Long id, JobApplication entity) {
        JobApplication existing = getById(id);
        existing.setCandidateName(entity.getCandidateName());
        existing.setEmail(entity.getEmail());
        existing.setPhoneNumber(entity.getPhoneNumber());
        existing.setJobRole(entity.getJobRole());
        existing.setQualification(entity.getQualification());
        existing.setExperience(entity.getExperience());
        if (entity.getApplicationStatus() != null && !entity.getApplicationStatus().isBlank()) {
            existing.setApplicationStatus(entity.getApplicationStatus());
        }
        return repository.save(existing);
    }

    public void delete(Long id) {
        JobApplication existing = getById(id);
        repository.delete(existing);
    }

    public List<JobApplication> getByJobRoleIgnoreCase(String jobRole) {
        return repository.findByJobRoleIgnoreCase(jobRole);
    }

    public List<JobApplication> getByQualificationIgnoreCase(String qualification) {
        return repository.findByQualificationIgnoreCase(qualification);
    }

    public List<JobApplication> getByExperienceGreaterThan(Double above) {
        return repository.findByExperienceGreaterThan(above);
    }

    private static final Set<String> ALLOWED_STATUSES = Set.of("SHORTLISTED", "REJECTED", "SELECTED");

    public JobApplication updateStatus(Long id, String status) {
        String newStatus = status.trim().toUpperCase();
        if (!ALLOWED_STATUSES.contains(newStatus)) {
            throw new BadRequestException("Invalid status '" + status + "'. Allowed values: SHORTLISTED, REJECTED, SELECTED");
        }
        JobApplication entity = getById(id);
        entity.setApplicationStatus(newStatus);
        return repository.save(entity);
    }
}
