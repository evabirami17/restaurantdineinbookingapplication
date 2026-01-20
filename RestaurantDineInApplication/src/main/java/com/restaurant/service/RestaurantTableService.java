package com.restaurant.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.restaurant.entity.RestaurantTable;
import com.restaurant.repository.RestaurantTableRepository;
@Service
public class RestaurantTableService {
   private final RestaurantTableRepository tableRepository;
   public RestaurantTableService(RestaurantTableRepository tableRepository) {
       this.tableRepository = tableRepository;
   }
   public List<RestaurantTable> getAllTables() {
       return tableRepository.findAll();
   }
   public List<RestaurantTable> getAvailableTables() {
       return tableRepository.findByAvailableTrue();
   }
   public RestaurantTable getTableById(Long id) {
	   return tableRepository.findById(id)
	           .orElseThrow(() -> new RuntimeException("Table not found"));
	}
}