package com.example.hospitalmanagement.repository;

import com.example.hospitalmanagement.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByDoctorNameIgnoreCase(String doctorName);

    List<Patient> findByDiseaseIgnoreCase(String disease);

    List<Patient> findByAgeGreaterThan(Integer above);
}
