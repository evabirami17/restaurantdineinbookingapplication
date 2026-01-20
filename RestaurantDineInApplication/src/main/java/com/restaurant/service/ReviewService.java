package com.restaurant.service;
import com.restaurant.entity.Review;
import com.restaurant.entity.User;
import com.restaurant.repository.ReviewRepository;
import com.restaurant.repository.UserRepository;
import com.restaurant.dto.ReviewRequest;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ReviewService {
   private final ReviewRepository reviewRepository;
   private final UserRepository userRepository;
   public ReviewService(ReviewRepository reviewRepository,
                        UserRepository userRepository) {
       this.reviewRepository = reviewRepository;
       this.userRepository = userRepository;
   }
   // 1️⃣ ADD REVIEW (USER)
   public Review addReview(String username, ReviewRequest request) {
       User user = userRepository.findByUsername(username)
               .orElseThrow(() -> new RuntimeException("User not found"));
       Review review = new Review();
       review.setRating(request.getRating());
       review.setComment(request.getComment());
       review.setUser(user);
       return reviewRepository.save(review);
   }
   // 2️⃣ GET MY REVIEWS (USER)
   public List<Review> getMyReviews(String username) {
       User user = userRepository.findByUsername(username)
               .orElseThrow(() -> new RuntimeException("User not found"));
       return reviewRepository.findByUser(user);
   }
   // 3️⃣ GET ALL REVIEWS (ADMIN)
   public List<Review> getAllReviews() {
       return reviewRepository.findAll();
   }
}