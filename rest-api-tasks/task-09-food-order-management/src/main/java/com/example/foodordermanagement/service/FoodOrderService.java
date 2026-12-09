package com.example.foodordermanagement.service;

import com.example.foodordermanagement.exception.*;
import com.example.foodordermanagement.model.FoodOrder;
import com.example.foodordermanagement.repository.FoodOrderRepository;
import com.example.foodordermanagement.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class FoodOrderService {

    private final FoodOrderRepository repository;

    public FoodOrderService(FoodOrderRepository repository) {
        this.repository = repository;
    }

    public FoodOrder create(FoodOrder entity) {
        entity.setOrderId(null);
        if (entity.getOrderStatus() == null || entity.getOrderStatus().isBlank()) {
            entity.setOrderStatus("PLACED");
        }
        if (entity.getOrderDate() == null) {
            entity.setOrderDate(LocalDate.now());
        }
        return repository.save(entity);
    }

    public List<FoodOrder> getAll() {
        return repository.findAll();
    }

    public FoodOrder getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("FoodOrder not found with id: " + id));
    }

    public FoodOrder update(Long id, FoodOrder entity) {
        FoodOrder existing = getById(id);
        existing.setCustomerName(entity.getCustomerName());
        existing.setPhoneNumber(entity.getPhoneNumber());
        existing.setFoodItem(entity.getFoodItem());
        existing.setQuantity(entity.getQuantity());
        existing.setTotalAmount(entity.getTotalAmount());
        if (entity.getOrderStatus() != null && !entity.getOrderStatus().isBlank()) {
            existing.setOrderStatus(entity.getOrderStatus());
        }
        if (entity.getOrderDate() != null) {
            existing.setOrderDate(entity.getOrderDate());
        }
        return repository.save(existing);
    }

    public void delete(Long id) {
        FoodOrder existing = getById(id);
        repository.delete(existing);
    }

    public List<FoodOrder> getByPhoneNumber(String phoneNumber) {
        return repository.findByPhoneNumber(phoneNumber);
    }

    public List<FoodOrder> getByOrderStatusIgnoreCase(String orderStatus) {
        return repository.findByOrderStatusIgnoreCase(orderStatus);
    }

    public List<FoodOrder> getByTotalAmountGreaterThan(Double above) {
        return repository.findByTotalAmountGreaterThan(above);
    }

    private static final Set<String> ALLOWED_STATUSES = Set.of("PREPARING", "READY", "DELIVERED");

    public FoodOrder updateStatus(Long id, String status) {
        String newStatus = status.trim().toUpperCase();
        if (!ALLOWED_STATUSES.contains(newStatus)) {
            throw new BadRequestException("Invalid status '" + status + "'. Allowed values: PREPARING, READY, DELIVERED");
        }
        FoodOrder entity = getById(id);
        entity.setOrderStatus(newStatus);
        return repository.save(entity);
    }
}
