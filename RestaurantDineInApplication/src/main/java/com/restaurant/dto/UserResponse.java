package com.restaurant.dto;
public class UserResponse {
   private Long id;
   private String name;
   private String username;
   private String email;
   private String phone;
   private String role;
   public Long getId() {
       return id;
   }
   public String getName() {
       return name;
   }
   public String getUsername() {
       return username;
   }
   public String getEmail() {
       return email;
   }
   public String getPhone() {
       return phone;
   }
   public String getRole() {
       return role;
   }
   public void setId(Long id) {
this.id = id;
   }
   public void setName(String name) {
       this.name = name;
   }
   public void setUsername(String username) {
       this.username = username;
   }
   public void setEmail(String email) {
       this.email = email;
   }
   public void setPhone(String phone) {
       this.phone = phone;
   }
   public void setRole(String role) {
       this.role = role;
   }
}