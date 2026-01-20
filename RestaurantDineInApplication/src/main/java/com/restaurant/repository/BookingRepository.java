package com.restaurant.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.restaurant.entity.Booking;
import com.restaurant.entity.User;
@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
   List<Booking> findByUserId(Long userId);
   List<Booking> findByBookingDate(String bookingDate);
   
}