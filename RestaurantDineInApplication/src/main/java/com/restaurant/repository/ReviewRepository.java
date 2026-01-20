package com.restaurant.repository;
import com.restaurant.entity.Review;
import com.restaurant.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ReviewRepository extends JpaRepository<Review, Long> {
   List<Review> findByUser(User user);
   
}