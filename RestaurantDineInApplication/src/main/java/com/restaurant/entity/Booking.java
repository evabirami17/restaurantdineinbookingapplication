package com.restaurant.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "bookings")
public class Booking {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String bookingDate;   // yyyy-MM-dd
   private String bookingTime;   // HH:mm
   private int persons;
   private String bookingType;   // FAMILY / FRIENDS / BUSINESS / PARTY
   private String status;        // CONFIRMED / CANCELLED
   @ManyToOne
   @JoinColumn(name = "user_id", nullable = false)
   private User user;
   /* Getters and Setters */
   public Long getId() {
       return id;
   }
   public String getBookingDate() {
       return bookingDate;
   }
   public String getBookingTime() {
       return bookingTime;
   }
   public int getPersons() {
       return persons;
   }
   public String getBookingType() {
       return bookingType;
   }
   public String getStatus() {
       return status;
   }
   public User getUser() {
       return user;
   }
   public void setId(Long id) {
this.id = id;
   }
   public void setBookingDate(String bookingDate) {
       this.bookingDate = bookingDate;
   }
   public void setBookingTime(String bookingTime) {
       this.bookingTime = bookingTime;
   }
   public void setPersons(int persons) {
       this.persons = persons;
   }
   public void setBookingType(String bookingType) {
       this.bookingType = bookingType;
   }
   public void setStatus(String status) {
       this.status = status;
   }
   public void setUser(User user) {
       this.user = user;
   }
}