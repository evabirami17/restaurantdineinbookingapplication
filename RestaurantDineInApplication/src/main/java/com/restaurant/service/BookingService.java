package com.restaurant.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.restaurant.dto.BookingRequest;
import com.restaurant.entity.Booking;
import com.restaurant.entity.User;
import com.restaurant.repository.BookingRepository;
import com.restaurant.repository.UserRepository;
@Service
public class BookingService {
   private final BookingRepository bookingRepository;
   private final UserRepository userRepository;
   public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository) {
       this.bookingRepository = bookingRepository;
       this.userRepository = userRepository;
   }
   // CREATE BOOKING
   public Booking createBooking(String username, BookingRequest request) {
       User user = userRepository.findByUsername(username)
               .orElseThrow(() -> new RuntimeException("User not found"));
       Booking booking = new Booking();
       booking.setBookingDate(request.getBookingDate());
       booking.setBookingTime(request.getBookingTime());
       booking.setPersons(request.getPersons());
       booking.setBookingType(request.getBookingType());
       booking.setStatus("CONFIRMED");
       booking.setUser(user);
       return bookingRepository.save(booking);
   }
   // GET BOOKINGS OF LOGGED-IN USER
   public List<Booking> getBookingsByUsername(String username) {
       User user = userRepository.findByUsername(username)
               .orElseThrow(() -> new RuntimeException("User not found"));
       return bookingRepository.findByUserId(user.getId());
   }
   // GET ALL BOOKINGS (ADMIN)
   public List<Booking> getAllBookings() {
       return bookingRepository.findAll();
   }
   // GET BOOKINGS BY DATE
   public List<Booking> getBookingsByDate(String date) {
       return bookingRepository.findByBookingDate(date);
   }
   // CANCEL BOOKING
   public void cancelBooking(Long id) {
       Booking booking = bookingRepository.findById(id)
               .orElseThrow(() -> new RuntimeException("Booking not found"));
       booking.setStatus("CANCELLED");
       bookingRepository.save(booking);
   }
}