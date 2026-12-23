package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.models.User;
import com.pluralsight.foodtruck.service.ReviewService;
import com.pluralsight.foodtruck.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/reviews")
@CrossOrigin

public class ReviewController {

    private ReviewService reviewService;
    private UserService userService;

    public ReviewController(ReviewService reviewService, UserService userService){
        this.reviewService = reviewService;
        this.userService = userService;
    }
    @GetMapping
    public List<Review> getAll(@RequestParam(required = false) Integer truckId){
        if (truckId != null){
            return reviewService.getReviewsByTruckId(truckId);
        }
        return reviewService.getAllReviews();
    }
    @GetMapping("/{id}")
    public Review getById(@PathVariable int id){
        Review review = reviewService.getReviewById(id);
        if (review == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Review " +id + "not found");
        }
        return review;
    }
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    @ResponseStatus(HttpStatus.CREATED)
    public Review create(@RequestBody Review review, Principal principal) {
        if (review.getRating() < 1 || review.getRating() > 5){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rating must be 1 to 5");
        }
        User user = userService.getByUserName(principal.getName());
        review.setUserId(user.getId());
        return reviewService.createReview(review);
    }
}

