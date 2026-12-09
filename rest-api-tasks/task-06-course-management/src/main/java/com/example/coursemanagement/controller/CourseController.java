package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.service.CourseService;
import com.example.coursemanagement.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Course create(@Valid @RequestBody Course entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<Course> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Course getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @Valid @RequestBody Course entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "Course deleted successfully with id: " + id);
    }

    @GetMapping("/trainer/{trainerName}")
    public List<Course> getByTrainerNameIgnoreCase(@PathVariable String trainerName) {
        return service.getByTrainerNameIgnoreCase(trainerName);
    }

    @GetMapping("/mode/{courseMode}")
    public List<Course> getByCourseModeIgnoreCase(@PathVariable String courseMode) {
        return service.getByCourseModeIgnoreCase(courseMode);
    }

    @GetMapping("/affordable")
    public List<Course> getByFeeLessThan(@RequestParam(defaultValue = "10000") Double below) {
        return service.getByFeeLessThan(below);
    }

    @PutMapping("/{id}/fee-duration")
    public Course updateFeeAndDuration(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return service.updateFeeAndDuration(id,
                RequestUtil.requireDouble(body, "fee"), RequestUtil.requireInt(body, "duration"));
    }
}
