package com.example.fooddelivery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fooddelivery.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

}
