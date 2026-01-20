package com.restaurant.service;
import com.restaurant.entity.Role;
import com.restaurant.entity.User;
import com.restaurant.exception.BadRequestException;
import com.restaurant.repository.UserRepository;
import com.restaurant.dto.LoginRequest;
import com.restaurant.dto.RegisterRequest;
import com.restaurant.dto.AuthResponse;
import com.restaurant.config.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
   private final UserRepository userRepository;
   private final PasswordEncoder passwordEncoder;
   private final AuthenticationManager authenticationManager;
   private final JwtUtil jwtUtil;
   public AuthService(
           UserRepository userRepository,
           PasswordEncoder passwordEncoder,
           AuthenticationManager authenticationManager,
           JwtUtil jwtUtil
   ) {
       this.userRepository = userRepository;
       this.passwordEncoder = passwordEncoder;
       this.authenticationManager = authenticationManager;
       this.jwtUtil = jwtUtil;
   }
   // ================= REGISTER =================
   public void register(RegisterRequest request) {
       if (userRepository.existsByEmail(request.getEmail())) {
           throw new BadRequestException("Email already exists");
       }
       if (userRepository.existsByUsername(request.getUsername())) {
           throw new BadRequestException("Username already exists");
       }
       User user = new User();
       user.setName(request.getName());
       user.setUsername(request.getUsername());
       user.setEmail(request.getEmail());
       user.setPassword(passwordEncoder.encode(request.getPassword()));
       // Default role
       user.setRole(Role.ROLE_USER);
       userRepository.save(user);
   }
   // ================= LOGIN =================
   public AuthResponse login(LoginRequest request) {
       try {
           Authentication authentication =
                   authenticationManager.authenticate(
                           new UsernamePasswordAuthenticationToken(
                                   request.getUsername(),
                                   request.getPassword()
                           )
                   );
           SecurityContextHolder.getContext().setAuthentication(authentication);
           String token = jwtUtil.generateToken(request.getUsername());
           return new AuthResponse(token);
       } catch (BadCredentialsException ex) {
           throw new RuntimeException("INVALID_CREDENTIALS");
       }
   }public boolean validateToken(String token) {
	   return jwtUtil.validateToken(token);
   }
   public String refreshToken(String token) {
      if (!jwtUtil.validateToken(token)) {
          throw new RuntimeException("Invalid JWT token");
      }
      return jwtUtil.refreshToken(token);
   }
}