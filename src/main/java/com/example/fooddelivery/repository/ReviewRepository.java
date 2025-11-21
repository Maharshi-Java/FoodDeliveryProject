package com.example.fooddelivery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fooddelivery.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

}
