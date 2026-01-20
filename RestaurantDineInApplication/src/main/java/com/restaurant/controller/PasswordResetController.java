package com.restaurant.controller;
import com.restaurant.dto.ForgotPasswordRequest;
import com.restaurant.dto.ResetPasswordRequest;
import com.restaurant.service.PasswordResetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/auth")
public class PasswordResetController {
   private final PasswordResetService passwordResetService;
   public PasswordResetController(PasswordResetService passwordResetService) {
       this.passwordResetService = passwordResetService;
   }
   /** FORGOT PASSWORD */
   @PostMapping("/forgot-password")
   public ResponseEntity<String> forgotPassword(
           @RequestBody ForgotPasswordRequest request) {
       passwordResetService.sendResetLink(request.getEmail());
       return ResponseEntity.ok("Password reset link generated");
   }
   /** RESET PASSWORD */
   @PostMapping("/reset-password")
   public ResponseEntity<String> resetPassword(
           @RequestBody ResetPasswordRequest request) {
       passwordResetService.resetPassword(
               request.getToken(),
               request.getNewPassword()
       );
       return ResponseEntity.ok("Password reset successful");
   }
}