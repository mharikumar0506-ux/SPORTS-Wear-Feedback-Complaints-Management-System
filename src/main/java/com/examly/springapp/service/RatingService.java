package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.model.Rating;

public interface RatingService {
    Rating saveRating(Rating rating);
    List<Rating> getAllRatings();
    Optional<Rating> getRatingById(Long id);
    void deleteRating(Long id);
}