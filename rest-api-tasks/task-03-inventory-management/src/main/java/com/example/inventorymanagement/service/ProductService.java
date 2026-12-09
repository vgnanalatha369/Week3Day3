package com.example.inventorymanagement.service;

import com.example.inventorymanagement.exception.*;
import com.example.inventorymanagement.model.Product;
import com.example.inventorymanagement.repository.ProductRepository;
import com.example.inventorymanagement.util.RequestUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product entity) {
        entity.setProductId(null);
        return repository.save(entity);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public Product update(Long id, Product entity) {
        Product existing = getById(id);
        existing.setProductName(entity.getProductName());
        existing.setCategory(entity.getCategory());
        existing.setPrice(entity.getPrice());
        existing.setQuantity(entity.getQuantity());
        existing.setBrand(entity.getBrand());
        existing.setDescription(entity.getDescription());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Product existing = getById(id);
        repository.delete(existing);
    }

    public List<Product> getByCategoryIgnoreCase(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public List<Product> getByQuantityLessThan(Integer below) {
        return repository.findByQuantityLessThan(below);
    }

    public Product updatePriceAndQuantity(Long id, double price, int quantity) {
        if (price < 0 || quantity < 0) {
            throw new BadRequestException("Price and quantity must not be negative");
        }
        Product product = getById(id);
        product.setPrice(price);
        product.setQuantity(quantity);
        return repository.save(product);
    }

    public Map<String, Object> getTotalInventoryValue() {
        List<Product> products = repository.findAll();
        double total = products.stream().mapToDouble(p -> p.getPrice() * p.getQuantity()).sum();
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalProducts", products.size());
        result.put("totalInventoryValue", total);
        return result;
    }
}
