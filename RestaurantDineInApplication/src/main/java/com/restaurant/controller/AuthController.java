package com.restaurant.controller;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.restaurant.config.JwtUtil;
import com.restaurant.dto.AuthResponse;
import com.restaurant.dto.LoginRequest;
import com.restaurant.dto.RegisterRequest;
import com.restaurant.service.AuthService;
import com.restaurant.service.PasswordResetService;

import jakarta.servlet.http.HttpServletRequest;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
   private final AuthService authService;
   private final JwtUtil jwtUtil;
  
   public AuthController(
           AuthService authService,
           PasswordResetService passwordResetService,
           JwtUtil jwtUtil
           
   ) {
       this.authService = authService;
       this.jwtUtil=jwtUtil;
       
   }
   @PostMapping("/register")
   public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
       authService.register(request);
       return ResponseEntity.ok("User registered successfully");
   }
   @PostMapping("/login")
   public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
       return ResponseEntity.ok(authService.login(request));
   }
   @GetMapping("/validate-token")
   public ResponseEntity<String> validateToken(
	       @RequestHeader("Authorization") String authHeader) {
	   String token = authHeader.substring(7); // remove "Bearer "
	   boolean isValid = authService.validateToken(token);
	   return isValid
	           ? ResponseEntity.ok("Token is valid")
	           : ResponseEntity.status(401).body("Invalid token");
	}
   @PostMapping("/refresh-token")
   public ResponseEntity<?> refreshToken(HttpServletRequest request) {
      String authHeader = request.getHeader("Authorization");
      if (authHeader == null || !authHeader.startsWith("Bearer ")) {
          return ResponseEntity
                  .status(HttpStatus.UNAUTHORIZED)
                  .body("Missing Authorization header");
      }
      String token = authHeader.substring(7);
      if (!jwtUtil.validateToken(token)) {
          return ResponseEntity
                  .status(HttpStatus.UNAUTHORIZED)
                  .body("Invalid or expired JWT token");
      }
      String username = jwtUtil.extractUsername(token);
      String newToken = jwtUtil.generateToken(username);
      return ResponseEntity.ok(
              Map.of("token", newToken)
      );
   }
   @PostMapping("/logout")
   public ResponseEntity<?> logout(HttpServletRequest request) {
      String authHeader = request.getHeader("Authorization");
      if (authHeader == null || !authHeader.startsWith("Bearer ")) {
          return ResponseEntity
                  .status(HttpStatus.BAD_REQUEST)
                  .body("Authorization header missing");
      }
      String token = authHeader.substring(7);
      if (!jwtUtil.validateToken(token)) {
          return ResponseEntity
                  .status(HttpStatus.UNAUTHORIZED)
                  .body("Invalid token");
      }
      // JWT is stateless → nothing to invalidate on server
      return ResponseEntity.ok("Logged out successfully");
   }
   
}