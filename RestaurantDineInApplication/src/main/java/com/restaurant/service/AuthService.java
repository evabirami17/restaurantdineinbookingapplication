package com.restaurant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.restaurant.entity.User;
import com.restaurant.repository.UserRepository;

@Service
public class AuthService {
   @Autowired
   private UserRepository userRepository;
   private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
   public void register(User user) {
       user.setPassword(encoder.encode(user.getPassword()));
       user.setRole("CUSTOMER");
       userRepository.save(user);
   }
   public User login(String email, String password) {
       User user = userRepository.findByEmail(email)
           .orElseThrow();
       if (!encoder.matches(password, user.getPassword())) {
           throw new RuntimeException("Invalid credentials");
       }
       return user;
   }
}