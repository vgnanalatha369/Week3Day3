package com.example.hospitalmanagement.controller;

import com.example.hospitalmanagement.model.Patient;
import com.example.hospitalmanagement.service.PatientService;
import com.example.hospitalmanagement.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Patient create(@Valid @RequestBody Patient entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<Patient> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Patient getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @Valid @RequestBody Patient entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "Patient deleted successfully with id: " + id);
    }

    @GetMapping("/doctor/{doctorName}")
    public List<Patient> getByDoctorNameIgnoreCase(@PathVariable String doctorName) {
        return service.getByDoctorNameIgnoreCase(doctorName);
    }

    @GetMapping("/disease/{disease}")
    public List<Patient> getByDiseaseIgnoreCase(@PathVariable String disease) {
        return service.getByDiseaseIgnoreCase(disease);
    }

    @GetMapping("/senior")
    public List<Patient> getByAgeGreaterThan(@RequestParam(defaultValue = "60") Integer above) {
        return service.getByAgeGreaterThan(above);
    }

    @PutMapping("/{id}/admission")
    public Patient updateAdmissionDetails(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return service.updateAdmissionDetails(id,
                RequestUtil.requireDate(body, "admissionDate"),
                RequestUtil.optionalString(body, "doctorName"),
                RequestUtil.optionalString(body, "disease"));
    }
}
