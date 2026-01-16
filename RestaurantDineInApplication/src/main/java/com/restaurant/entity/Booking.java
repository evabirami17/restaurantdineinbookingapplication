package com.restaurant.entity;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(name = "bookings")
public class Booking {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String name;
   private LocalDate date;
   private LocalTime time;
   private int persons;
   private String bookingType;
   @ManyToOne
   @JoinColumn(name = "user_id")
   private User user;
   // ===== GETTERS =====
   public Long getId() {
       return id;
   }
   public String getName() {
       return name;
   }
   public LocalDate getDate() {
       return date;
   }
   public LocalTime getTime() {
       return time;
   }
   public int getPersons() {
       return persons;
   }
   public String getBookingType() {
       return bookingType;
   }
   public User getUser() {
       return user;
   }
   // ===== SETTERS =====
   public void setId(Long id) {
this.id = id;
   }
   public void setName(String name) {
       this.name = name;
   }
   public void setDate(LocalDate date) {
       this.date = date;
   }
   public void setTime(LocalTime time) {
       this.time = time;
   }
   public void setPersons(int persons) {
       this.persons = persons;
   }
   public void setBookingType(String bookingType) {
       this.bookingType = bookingType;
   }
   public void setUser(User user) {
       this.user = user;
   }
}
