package com.tiffin.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tiffin.app.model.FoodItem;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
}
