package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository){
        this.reviewRepository = reviewRepository;
    }
    public List<Review> getAllReviews(){
        return reviewRepository.findAll();
    }
    public List<Review> getReviewsByTruckId(int truckId){
        return reviewRepository.findByTruckId(truckId);
    }
    public Review createReview(Review review){
        review.setReviewId(0);
        return reviewRepository.save(review);
    }
    public Review getReviewById(int id){
        return reviewRepository.findById(id).orElse(null);
    }

}
