package com.restaurant.controller;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.restaurant.dto.BookingRequest;
import com.restaurant.entity.Booking;
import com.restaurant.service.BookingService;
@RestController
@RequestMapping("/api/bookings")
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
public class BookingController {
   private final BookingService bookingService;
   public BookingController(BookingService bookingService) {
       this.bookingService = bookingService;
   }
   
   @PostMapping
   public ResponseEntity<Booking> createBooking(
           Authentication authentication,
           @RequestBody BookingRequest request) {
       String username = authentication.getName();
       Booking booking = bookingService.createBooking(username, request);
       return ResponseEntity.ok(booking);
   }
   /**
    * GET BOOKINGS OF LOGGED-IN USER
    
    */
   @GetMapping("/my")
   public ResponseEntity<List<Booking>> myBookings(Authentication authentication) {
       String username = authentication.getName();
       return ResponseEntity.ok(bookingService.getBookingsByUsername(username));
   }
   /**
    * GET ALL BOOKINGS (ADMIN ONLY)
    
    */
   @GetMapping
   @PreAuthorize("hasAuthority('ROLE_ADMIN')")
   public ResponseEntity<List<Booking>> getAllBookings() {
       return ResponseEntity.ok(bookingService.getAllBookings());
   }
   /**
    * GET BOOKINGS BY DATE (ADMIN)
 
    */
   @GetMapping("/date/{date}")
   @PreAuthorize("hasAuthority('ROLE_ADMIN')")
   public ResponseEntity<List<Booking>> getBookingsByDate(@PathVariable String date) {
       return ResponseEntity.ok(bookingService.getBookingsByDate(date));
   }
   /**
    * CANCEL BOOKING
    
    */
   @PatchMapping("/{id}/cancel")
   public ResponseEntity<String> cancelBooking(@PathVariable Long id) {
       bookingService.cancelBooking(id);
       return ResponseEntity.ok("Booking cancelled successfully");
   }
}