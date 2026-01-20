package com.restaurant.dto;
public class BookingRequest {
   private String bookingDate;
   private String bookingTime;
   private int persons;
   private String bookingType;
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
}