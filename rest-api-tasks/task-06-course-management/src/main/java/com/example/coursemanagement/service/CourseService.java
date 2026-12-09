package com.example.coursemanagement.service;

import com.example.coursemanagement.exception.*;
import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.repository.CourseRepository;
import com.example.coursemanagement.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public Course create(Course entity) {
        entity.setCourseId(null);
        return repository.save(entity);
    }

    public List<Course> getAll() {
        return repository.findAll();
    }

    public Course getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    public Course update(Long id, Course entity) {
        Course existing = getById(id);
        existing.setCourseName(entity.getCourseName());
        existing.setCourseDescription(entity.getCourseDescription());
        existing.setDuration(entity.getDuration());
        existing.setFee(entity.getFee());
        existing.setTrainerName(entity.getTrainerName());
        existing.setCourseMode(entity.getCourseMode());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Course existing = getById(id);
        repository.delete(existing);
    }

    public List<Course> getByTrainerNameIgnoreCase(String trainerName) {
        return repository.findByTrainerNameIgnoreCase(trainerName);
    }

    public List<Course> getByCourseModeIgnoreCase(String courseMode) {
        return repository.findByCourseModeIgnoreCase(courseMode);
    }

    public List<Course> getByFeeLessThan(Double below) {
        return repository.findByFeeLessThan(below);
    }

    public Course updateFeeAndDuration(Long id, double fee, int duration) {
        if (fee < 0 || duration < 0) {
            throw new BadRequestException("Fee and duration must not be negative");
        }
        Course course = getById(id);
        course.setFee(fee);
        course.setDuration(duration);
        return repository.save(course);
    }
}
