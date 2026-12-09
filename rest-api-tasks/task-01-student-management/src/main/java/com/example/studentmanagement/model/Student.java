package com.example.studentmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    @NotBlank(message = "studentName is required")
    private String studentName;

    @NotBlank(message = "email is required")
    @Email(message = "email must be a valid email address")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "department is required")
    private String department;

    @NotNull(message = "semester is required")
    @PositiveOrZero(message = "semester must not be negative")
    private Integer semester;

    @NotBlank(message = "phoneNumber is required")
    private String phoneNumber;

    @NotNull(message = "percentage is required")
    @PositiveOrZero(message = "percentage must not be negative")
    private Double percentage;

    public Student() {
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }
}
