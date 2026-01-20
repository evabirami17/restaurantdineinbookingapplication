package com.restaurant.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "reviews")
public class Review {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private int rating;
   private String comment;
   @ManyToOne
   @JoinColumn(name = "user_id", nullable = false)
   private User user;
   // getters and setters
   public Long getId() {
       return id;
   }
   public int getRating() {
       return rating;
   }
   public void setRating(int rating) {
       this.rating = rating;
   }
   public String getComment() {
       return comment;
   }
   public void setComment(String comment) {
       this.comment = comment;
   }
   public User getUser() {
       return user;
   }
   public void setUser(User user) {
       this.user = user;
   }
}