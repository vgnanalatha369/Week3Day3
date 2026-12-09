package com.example.vehicleservice.controller;

import com.example.vehicleservice.model.ServiceRecord;
import com.example.vehicleservice.service.ServiceRecordService;
import com.example.vehicleservice.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/services")
public class ServiceRecordController {

    private final ServiceRecordService service;

    public ServiceRecordController(ServiceRecordService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceRecord create(@Valid @RequestBody ServiceRecord entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<ServiceRecord> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ServiceRecord getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public ServiceRecord update(@PathVariable Long id, @Valid @RequestBody ServiceRecord entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "ServiceRecord deleted successfully with id: " + id);
    }

    @GetMapping("/vehicle/{vehicleNumber}")
    public List<ServiceRecord> getByVehicleNumberIgnoreCase(@PathVariable String vehicleNumber) {
        return service.getByVehicleNumberIgnoreCase(vehicleNumber);
    }

    @GetMapping("/status/{serviceStatus}")
    public List<ServiceRecord> getByServiceStatusIgnoreCase(@PathVariable String serviceStatus) {
        return service.getByServiceStatusIgnoreCase(serviceStatus);
    }

    @GetMapping("/expensive")
    public List<ServiceRecord> getByServiceCostGreaterThan(@RequestParam(defaultValue = "5000") Double above) {
        return service.getByServiceCostGreaterThan(above);
    }

    @PutMapping("/{id}/complete")
    public ServiceRecord markCompleted(@PathVariable Long id) {
        return service.markCompleted(id);
    }
}
