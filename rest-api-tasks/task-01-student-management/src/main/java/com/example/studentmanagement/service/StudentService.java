package com.example.studentmanagement.service;

import com.example.studentmanagement.exception.*;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(Student entity) {
        entity.setStudentId(null);
        if (repository.existsByEmail(entity.getEmail())) {
            throw new DuplicateResourceException("Student already exists with email: " + entity.getEmail());
        }
        return repository.save(entity);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student update(Long id, Student entity) {
        Student existing = getById(id);
        if (repository.existsByEmailAndStudentIdNot(entity.getEmail(), id)) {
            throw new DuplicateResourceException("Student already exists with email: " + entity.getEmail());
        }
        existing.setStudentName(entity.getStudentName());
        existing.setEmail(entity.getEmail());
        existing.setDepartment(entity.getDepartment());
        existing.setSemester(entity.getSemester());
        existing.setPhoneNumber(entity.getPhoneNumber());
        existing.setPercentage(entity.getPercentage());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Student existing = getById(id);
        repository.delete(existing);
    }

    public List<Student> getByDepartmentIgnoreCase(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<Student> getByPercentageGreaterThan(Double above) {
        return repository.findByPercentageGreaterThan(above);
    }

}
