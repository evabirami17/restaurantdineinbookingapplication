package com.restaurant.controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.entity.RestaurantTable;
import com.restaurant.service.RestaurantTableService;
@RestController
@RequestMapping("/api/tables")
public class RestaurantTableController {
   private final RestaurantTableService tableService;
   public RestaurantTableController(RestaurantTableService tableService) {
       this.tableService = tableService;
   }
   // Get all tables
   @GetMapping
   public List<RestaurantTable> getAllTables() {
       return tableService.getAllTables();
   }
   // Get only available tables
   @GetMapping("/available")
   public List<RestaurantTable> getAvailableTables() {
       return tableService.getAvailableTables();
   }
   @GetMapping("/{id}")
   public RestaurantTable getById(@PathVariable("id") Long id) {
	   return tableService.getTableById(id);
   }
}