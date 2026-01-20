package com.restaurant.config;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.restaurant.entity.RestaurantTable;
import com.restaurant.entity.Role;
import com.restaurant.entity.User;
import com.restaurant.repository.RestaurantTableRepository;
import com.restaurant.repository.UserRepository;
@Configuration
public class DataInitializer {
   @Bean
   CommandLineRunner initData(
           UserRepository userRepository,
           PasswordEncoder passwordEncoder
   ) {
       return args -> {
           // Create ADMIN 
           if (!userRepository.existsByUsername("admin")) {
               User admin = new User();
               admin.setName("System Admin");
               admin.setUsername("admin");
               admin.setEmail("admin@gmail.com");
               admin.setPassword(passwordEncoder.encode("admin123"));
               admin.setRole(Role.ROLE_ADMIN);
               userRepository.save(admin);
               System.out.println("Admin user created");
           }
       };
   }
   @Bean
   CommandLineRunner initTables(RestaurantTableRepository tableRepository) {
       return args -> {
           // Prevent duplicate insert on every restart
           if (tableRepository.count() > 0) return;
           for (int i = 1; i <= 10; i++) {
               RestaurantTable table = new RestaurantTable();
               table.setTableNumber(i);
               table.setCapacity(i <= 4 ? 4 : 6);
               table.setAvailable(true);
               tableRepository.save(table);
           }
           System.out.println("Restaurant tables initialized");
};}}
