package com.example.jobportal.repository;

import com.example.jobportal.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByJobRoleIgnoreCase(String jobRole);

    List<JobApplication> findByQualificationIgnoreCase(String qualification);

    List<JobApplication> findByExperienceGreaterThan(Double above);
}
