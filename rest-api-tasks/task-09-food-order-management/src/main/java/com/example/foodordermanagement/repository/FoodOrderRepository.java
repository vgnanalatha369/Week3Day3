package com.example.foodordermanagement.repository;

import com.example.foodordermanagement.model.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {

    List<FoodOrder> findByPhoneNumber(String phoneNumber);

    List<FoodOrder> findByOrderStatusIgnoreCase(String orderStatus);

    List<FoodOrder> findByTotalAmountGreaterThan(Double above);
}
