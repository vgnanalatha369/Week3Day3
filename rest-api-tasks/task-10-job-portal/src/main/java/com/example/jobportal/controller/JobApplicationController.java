package com.example.jobportal.controller;

import com.example.jobportal.model.JobApplication;
import com.example.jobportal.service.JobApplicationService;
import com.example.jobportal.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplication create(@Valid @RequestBody JobApplication entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<JobApplication> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public JobApplication getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public JobApplication update(@PathVariable Long id, @Valid @RequestBody JobApplication entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "JobApplication deleted successfully with id: " + id);
    }

    @GetMapping("/role/{jobRole}")
    public List<JobApplication> getByJobRoleIgnoreCase(@PathVariable String jobRole) {
        return service.getByJobRoleIgnoreCase(jobRole);
    }

    @GetMapping("/qualification/{qualification}")
    public List<JobApplication> getByQualificationIgnoreCase(@PathVariable String qualification) {
        return service.getByQualificationIgnoreCase(qualification);
    }

    @GetMapping("/experienced")
    public List<JobApplication> getByExperienceGreaterThan(@RequestParam(defaultValue = "2") Double above) {
        return service.getByExperienceGreaterThan(above);
    }

    @PutMapping("/{id}/status")
    public JobApplication updateStatus(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return service.updateStatus(id, RequestUtil.requireString(body, "applicationStatus"));
    }
}
