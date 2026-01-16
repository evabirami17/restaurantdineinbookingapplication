package com.restaurant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.restaurant.entity.User;
import com.restaurant.service.AuthService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {
   @Autowired
   private AuthService authService;
   @GetMapping("/register")
   public String registerPage() {
       return "register";
   }
   @PostMapping("/register")
   public String register(User user) {
       authService.register(user);
       return "redirect:/login";
   }
   @GetMapping("/login")
   public String loginPage() {
       return "login";
   }
   @PostMapping("/login")
   public String login(@RequestParam String email,
                       @RequestParam String password,
                       HttpSession session) {
       User user = authService.login(email, password);
       session.setAttribute("user", user);
       return "redirect:/home";
   }
}