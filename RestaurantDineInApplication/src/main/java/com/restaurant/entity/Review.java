package com.restaurant.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "reviews")

public class Review {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private int rating;
   @Column(length = 1000)
   private String comment;
   @ManyToOne
   @JoinColumn(name = "user_id")
   private User user;
   // ===== GETTERS =====
   public Long getId() {
       return id;
   }
   public int getRating() {
       return rating;
   }
   public String getComment() {
       return comment;
   }
   public User getUser() {
       return user;
   }
   // ===== SETTERS =====
   public void setId(Long id) {
this.id = id;
   }
   public void setRating(int rating) {
       this.rating = rating;
   }
   public void setComment(String comment) {
       this.comment = comment;
   }
   public void setUser(User user) {
       this.user = user;
   }
}