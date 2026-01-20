package com.restaurant.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "password_reset_tokens")
public class PasswordResetToken {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @Column(unique = true, nullable = false)
   private String token;
   @Column(nullable = false)
   private LocalDateTime expiryTime;
   @OneToOne
   @JoinColumn(name = "user_id", nullable = false)
   private User user;
   public Long getId() {
       return id;
   }
   public String getToken() {
       return token;
   }
   public void setToken(String token) {
       this.token = token;
   }
   public LocalDateTime getExpiryTime() {
       return expiryTime;
   }
   public void setExpiryTime(LocalDateTime expiryTime) {
       this.expiryTime = expiryTime;
   }
   public User getUser() {
       return user;
   }
   public void setUser(User user) {
       this.user = user;
   }
}