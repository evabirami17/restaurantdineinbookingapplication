package com.restaurant.dto;
public class AuthResponse {
   private String token;
   private String tokenType = "Bearer";
   public AuthResponse(String token) {
       this.token = token;
   }
   public String getToken() {
       return token;
   }
  
}