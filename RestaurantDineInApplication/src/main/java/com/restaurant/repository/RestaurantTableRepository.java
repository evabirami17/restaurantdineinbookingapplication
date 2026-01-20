package com.restaurant.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurant.entity.RestaurantTable;
public interface RestaurantTableRepository
       extends JpaRepository<RestaurantTable, Long> {
	List<RestaurantTable> findByAvailableTrue();
}