package com.example.vehicleservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "service_records")
public class ServiceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;

    @NotBlank(message = "ownerName is required")
    private String ownerName;

    @NotBlank(message = "vehicleNumber is required")
    private String vehicleNumber;

    @NotBlank(message = "vehicleModel is required")
    private String vehicleModel;

    @NotBlank(message = "serviceType is required")
    private String serviceType;

    @NotNull(message = "serviceCost is required")
    @PositiveOrZero(message = "serviceCost must not be negative")
    private Double serviceCost;

    @NotNull(message = "serviceDate is required")
    private LocalDate serviceDate;

    @Pattern(regexp = "(?i)PENDING|COMPLETED", message = "serviceStatus must be PENDING or COMPLETED")
    private String serviceStatus;

    public ServiceRecord() {
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public Double getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(Double serviceCost) {
        this.serviceCost = serviceCost;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public String getServiceStatus() {
        return serviceStatus;
    }

    public void setServiceStatus(String serviceStatus) {
        this.serviceStatus = serviceStatus;
    }
}
