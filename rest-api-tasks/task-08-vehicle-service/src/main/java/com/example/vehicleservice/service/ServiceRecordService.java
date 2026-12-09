package com.example.vehicleservice.service;

import com.example.vehicleservice.exception.*;
import com.example.vehicleservice.model.ServiceRecord;
import com.example.vehicleservice.repository.ServiceRecordRepository;
import com.example.vehicleservice.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class ServiceRecordService {

    private final ServiceRecordRepository repository;

    public ServiceRecordService(ServiceRecordRepository repository) {
        this.repository = repository;
    }

    public ServiceRecord create(ServiceRecord entity) {
        entity.setServiceId(null);
        if (entity.getServiceStatus() == null || entity.getServiceStatus().isBlank()) {
            entity.setServiceStatus("PENDING");
        }
        return repository.save(entity);
    }

    public List<ServiceRecord> getAll() {
        return repository.findAll();
    }

    public ServiceRecord getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ServiceRecord not found with id: " + id));
    }

    public ServiceRecord update(Long id, ServiceRecord entity) {
        ServiceRecord existing = getById(id);
        existing.setOwnerName(entity.getOwnerName());
        existing.setVehicleNumber(entity.getVehicleNumber());
        existing.setVehicleModel(entity.getVehicleModel());
        existing.setServiceType(entity.getServiceType());
        existing.setServiceCost(entity.getServiceCost());
        existing.setServiceDate(entity.getServiceDate());
        if (entity.getServiceStatus() != null && !entity.getServiceStatus().isBlank()) {
            existing.setServiceStatus(entity.getServiceStatus());
        }
        return repository.save(existing);
    }

    public void delete(Long id) {
        ServiceRecord existing = getById(id);
        repository.delete(existing);
    }

    public List<ServiceRecord> getByVehicleNumberIgnoreCase(String vehicleNumber) {
        return repository.findByVehicleNumberIgnoreCase(vehicleNumber);
    }

    public List<ServiceRecord> getByServiceStatusIgnoreCase(String serviceStatus) {
        return repository.findByServiceStatusIgnoreCase(serviceStatus);
    }

    public List<ServiceRecord> getByServiceCostGreaterThan(Double above) {
        return repository.findByServiceCostGreaterThan(above);
    }

    public ServiceRecord markCompleted(Long id) {
        ServiceRecord record = getById(id);
        if (!"PENDING".equalsIgnoreCase(record.getServiceStatus())) {
            throw new BadRequestException(
                    "Only PENDING services can be marked COMPLETED. Current status: " + record.getServiceStatus());
        }
        record.setServiceStatus("COMPLETED");
        return repository.save(record);
    }
}
