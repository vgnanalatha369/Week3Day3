package com.example.coursemanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    @NotBlank(message = "courseName is required")
    private String courseName;

    @Column(length = 1000)
    private String courseDescription;

    @NotNull(message = "duration is required")
    @PositiveOrZero(message = "duration must not be negative")
    private Integer duration;

    @NotNull(message = "fee is required")
    @PositiveOrZero(message = "fee must not be negative")
    private Double fee;

    @NotBlank(message = "trainerName is required")
    private String trainerName;

    @NotBlank(message = "courseMode is required")
    @Pattern(regexp = "(?i)ONLINE|OFFLINE", message = "courseMode must be ONLINE or OFFLINE")
    private String courseMode;

    public Course() {
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseDescription() {
        return courseDescription;
    }

    public void setCourseDescription(String courseDescription) {
        this.courseDescription = courseDescription;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Double getFee() {
        return fee;
    }

    public void setFee(Double fee) {
        this.fee = fee;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    public String getCourseMode() {
        return courseMode;
    }

    public void setCourseMode(String courseMode) {
        this.courseMode = courseMode;
    }
}
