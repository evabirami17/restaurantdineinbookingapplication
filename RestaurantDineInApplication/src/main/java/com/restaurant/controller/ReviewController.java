package com.restaurant.controller;
import com.restaurant.entity.Review;
import com.restaurant.dto.ReviewRequest;
import com.restaurant.service.ReviewService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
   private final ReviewService reviewService;
   public ReviewController(ReviewService reviewService) {
       this.reviewService = reviewService;
   }
   // 1️ POST /api/reviews  (USER)
   @PostMapping
   @PreAuthorize("hasRole('USER')")
   public Review addReview(Authentication authentication,
                           @RequestBody ReviewRequest request) {
       return reviewService.addReview(authentication.getName(), request);
   }
   // 2️ GET /api/reviews/my  (USER)
   @GetMapping("/my")
   @PreAuthorize("hasRole('USER')")
   public List<Review> myReviews(Authentication authentication) {
       return reviewService.getMyReviews(authentication.getName());
   }
   // 3️ GET /api/reviews  (ADMIN)
   @GetMapping
   @PreAuthorize("hasRole('ADMIN')")
   public List<Review> getAllReviews() {
       return reviewService.getAllReviews();
   }
}