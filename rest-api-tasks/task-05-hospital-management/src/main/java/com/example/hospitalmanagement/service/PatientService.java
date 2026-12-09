package com.example.hospitalmanagement.service;

import com.example.hospitalmanagement.exception.*;
import com.example.hospitalmanagement.model.Patient;
import com.example.hospitalmanagement.repository.PatientRepository;
import com.example.hospitalmanagement.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient create(Patient entity) {
        entity.setPatientId(null);
        return repository.save(entity);
    }

    public List<Patient> getAll() {
        return repository.findAll();
    }

    public Patient getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
    }

    public Patient update(Long id, Patient entity) {
        Patient existing = getById(id);
        existing.setPatientName(entity.getPatientName());
        existing.setAge(entity.getAge());
        existing.setGender(entity.getGender());
        existing.setPhoneNumber(entity.getPhoneNumber());
        existing.setDisease(entity.getDisease());
        existing.setDoctorName(entity.getDoctorName());
        existing.setAdmissionDate(entity.getAdmissionDate());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Patient existing = getById(id);
        repository.delete(existing);
    }

    public List<Patient> getByDoctorNameIgnoreCase(String doctorName) {
        return repository.findByDoctorNameIgnoreCase(doctorName);
    }

    public List<Patient> getByDiseaseIgnoreCase(String disease) {
        return repository.findByDiseaseIgnoreCase(disease);
    }

    public List<Patient> getByAgeGreaterThan(Integer above) {
        return repository.findByAgeGreaterThan(above);
    }

    public Patient updateAdmissionDetails(Long id, LocalDate admissionDate, String doctorName, String disease) {
        Patient patient = getById(id);
        patient.setAdmissionDate(admissionDate);
        if (doctorName != null) {
            patient.setDoctorName(doctorName);
        }
        if (disease != null) {
            patient.setDisease(disease);
        }
        return repository.save(patient);
    }
}
