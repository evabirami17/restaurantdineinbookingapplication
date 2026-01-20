package com.restaurant.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.restaurant.entity.Role;
import com.restaurant.entity.User;
import com.restaurant.repository.UserRepository;
@Service

public class UserService {
   public UserService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}
   private final UserRepository userRepository;
   public User getByUsername(String username) {
       return userRepository.findByUsername(username)
               .orElseThrow(() -> new RuntimeException("User not found"));
   }
   public User getById(Long id) {
       return userRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("User not found"));
   }
   public List<User> getUsersByRole(Role role) {
       return userRepository.findByRole(role);
   }
}
   