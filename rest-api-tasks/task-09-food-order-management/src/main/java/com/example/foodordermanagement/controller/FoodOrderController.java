package com.example.foodordermanagement.controller;

import com.example.foodordermanagement.model.FoodOrder;
import com.example.foodordermanagement.service.FoodOrderService;
import com.example.foodordermanagement.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {

    private final FoodOrderService service;

    public FoodOrderController(FoodOrderService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FoodOrder create(@Valid @RequestBody FoodOrder entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<FoodOrder> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public FoodOrder getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public FoodOrder update(@PathVariable Long id, @Valid @RequestBody FoodOrder entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "FoodOrder deleted successfully with id: " + id);
    }

    @GetMapping("/phone/{phoneNumber}")
    public List<FoodOrder> getByPhoneNumber(@PathVariable String phoneNumber) {
        return service.getByPhoneNumber(phoneNumber);
    }

    @GetMapping("/status/{orderStatus}")
    public List<FoodOrder> getByOrderStatusIgnoreCase(@PathVariable String orderStatus) {
        return service.getByOrderStatusIgnoreCase(orderStatus);
    }

    @GetMapping("/high-value")
    public List<FoodOrder> getByTotalAmountGreaterThan(@RequestParam(defaultValue = "500") Double above) {
        return service.getByTotalAmountGreaterThan(above);
    }

    @PutMapping("/{id}/status")
    public FoodOrder updateStatus(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return service.updateStatus(id, RequestUtil.requireString(body, "orderStatus"));
    }
}
