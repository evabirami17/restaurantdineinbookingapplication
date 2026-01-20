package com.restaurant.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.entity.Role;
import com.restaurant.entity.User;
import com.restaurant.service.UserService;

@RestController

@RequestMapping("/api/users")

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {

        this.userService = userService;

    }

    @GetMapping("/me")

    public ResponseEntity<User> getMyProfile(Authentication authentication) {

        String username = authentication.getName();

        User user = userService.getByUsername(username);

        return ResponseEntity.ok(user);

    }

    @PreAuthorize("hasRole('ADMIN')")

    @GetMapping("/{id}")

    public ResponseEntity<User> getUserById(@PathVariable Long id) {

        User user = userService.getById(id);

        return ResponseEntity.ok(user);

    }
    
    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable Role role) {
        return ResponseEntity.ok(userService.getUsersByRole(role));
    }
 }
 