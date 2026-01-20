package com.restaurant.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "food_menu")
public class FoodMenu {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String name;
   private String category;   // STARTER / MAIN / DESSERT
   private double price;
   private String imageUrl;
   private String description;
   @Column(nullable = false)
   private Boolean available = true;
   // getters and setters
   public Boolean getAvailable() {
       return available;
   }
   public void setAvailable(Boolean available) {
       this.available = available;
   }

 
   public Long getId() {
       return id;
   }
   public String getName() {
       return name;
   }
   public String getCategory() {
       return category;
   }
   public double getPrice() {
       return price;
   }
   public String getImageUrl() {
       return imageUrl;
   }
   public String getDescription() {
       return description;
   }
   public void setId(Long id) {
this.id = id;
   }
   public void setName(String name) {
       this.name = name;
   }
   public void setCategory(String category) {
       this.category = category;
   }
   public void setPrice(double price) {
       this.price = price;
   }
   public void setImageUrl(String imageUrl) {
       this.imageUrl = imageUrl;
   }
   public void setDescription(String description) {
       this.description = description;
   }
}