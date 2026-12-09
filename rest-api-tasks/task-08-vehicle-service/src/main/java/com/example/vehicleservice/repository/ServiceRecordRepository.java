package com.example.vehicleservice.repository;

import com.example.vehicleservice.model.ServiceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, Long> {

    List<ServiceRecord> findByVehicleNumberIgnoreCase(String vehicleNumber);

    List<ServiceRecord> findByServiceStatusIgnoreCase(String serviceStatus);

    List<ServiceRecord> findByServiceCostGreaterThan(Double above);
}
