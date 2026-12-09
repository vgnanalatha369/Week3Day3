package com.example.employeemanagement.service;

import com.example.employeemanagement.exception.*;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee create(Employee entity) {
        entity.setEmployeeId(null);
        if (repository.existsByEmail(entity.getEmail())) {
            throw new DuplicateResourceException("Employee already exists with email: " + entity.getEmail());
        }
        return repository.save(entity);
    }

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    public Employee update(Long id, Employee entity) {
        Employee existing = getById(id);
        if (repository.existsByEmailAndEmployeeIdNot(entity.getEmail(), id)) {
            throw new DuplicateResourceException("Employee already exists with email: " + entity.getEmail());
        }
        existing.setEmployeeName(entity.getEmployeeName());
        existing.setEmail(entity.getEmail());
        existing.setDepartment(entity.getDepartment());
        existing.setDesignation(entity.getDesignation());
        existing.setSalary(entity.getSalary());
        existing.setJoiningDate(entity.getJoiningDate());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Employee existing = getById(id);
        repository.delete(existing);
    }

    public List<Employee> getByDepartmentIgnoreCase(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<Employee> getBySalaryGreaterThan(Double above) {
        return repository.findBySalaryGreaterThan(above);
    }

    public Employee updateSalary(Long id, double salary) {
        if (salary < 0) {
            throw new BadRequestException("Salary must not be negative");
        }
        Employee employee = getById(id);
        employee.setSalary(salary);
        return repository.save(employee);
    }
}
