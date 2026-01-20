package com.restaurant.entity;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "users")
public class User {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String name;
   @Column(unique = true, nullable = false)
   private String username;
   @Column(unique = true, nullable = false)
   private String email;
   private String phone;
   @Column(nullable = false)
   private String password;
   @Enumerated(EnumType.STRING)
   @Column(nullable = false)
   private Role role; // USER / ADMIN
 
   public Role getRole() {
	return role;
}
   public void setRole(Role role) {
	this.role = role;
   }
   @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
   private List<Booking> bookings;
  
   /* Getters and Setters */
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
   public String getPassword() {
       return password;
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
   public void setPassword(String password) {
       this.password = password;
   }
   
}