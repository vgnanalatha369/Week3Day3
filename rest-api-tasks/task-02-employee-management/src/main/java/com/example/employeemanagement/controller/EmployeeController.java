package com.example.employeemanagement.controller;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.service.EmployeeService;
import com.example.employeemanagement.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@Valid @RequestBody Employee entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @Valid @RequestBody Employee entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "Employee deleted successfully with id: " + id);
    }

    @GetMapping("/department/{department}")
    public List<Employee> getByDepartmentIgnoreCase(@PathVariable String department) {
        return service.getByDepartmentIgnoreCase(department);
    }

    @GetMapping("/high-salary")
    public List<Employee> getBySalaryGreaterThan(@RequestParam(defaultValue = "50000") Double above) {
        return service.getBySalaryGreaterThan(above);
    }

    @PutMapping("/{id}/salary")
    public Employee updateSalary(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return service.updateSalary(id, RequestUtil.requireDouble(body, "salary"));
    }
}
