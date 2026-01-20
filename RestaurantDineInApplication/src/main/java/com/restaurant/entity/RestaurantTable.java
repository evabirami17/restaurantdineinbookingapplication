package com.restaurant.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "restaurant_tables")
public class RestaurantTable {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @Column(name = "table_number", nullable = false, unique = true)
   private int tableNumber;
   @Column(nullable = false)
   private int capacity; // number of seats
   @Column(nullable = false)
   private boolean available = true;
   // Getters & Setters
   public Long getId() {
       return id;
   }
   public int getTableNumber() {
       return tableNumber;
   }
   public void setTableNumber(int tableNumber) {
       this.tableNumber = tableNumber;
   }
   public int getCapacity() {
       return capacity;
   }
   public void setCapacity(int capacity) {
       this.capacity = capacity;
   }
   public boolean isAvailable() {
       return available;
   }
   public void setAvailable(boolean available) {
       this.available = available;
   }
}