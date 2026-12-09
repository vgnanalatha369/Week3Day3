package com.example.inventorymanagement.controller;

import com.example.inventorymanagement.model.Product;
import com.example.inventorymanagement.service.ProductService;
import com.example.inventorymanagement.util.RequestUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody Product entity) {
        return service.create(entity);
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody Product entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        service.delete(id);
        return Map.of("message", "Product deleted successfully with id: " + id);
    }

    @GetMapping("/category/{category}")
    public List<Product> getByCategoryIgnoreCase(@PathVariable String category) {
        return service.getByCategoryIgnoreCase(category);
    }

    @GetMapping("/low-stock")
    public List<Product> getByQuantityLessThan(@RequestParam(defaultValue = "10") Integer below) {
        return service.getByQuantityLessThan(below);
    }

    @PutMapping("/{id}/price-quantity")
    public Product updatePriceAndQuantity(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return service.updatePriceAndQuantity(id,
                RequestUtil.requireDouble(body, "price"), RequestUtil.requireInt(body, "quantity"));
    }

    @GetMapping("/inventory-value")
    public Map<String, Object> getTotalInventoryValue() {
        return service.getTotalInventoryValue();
    }
}
