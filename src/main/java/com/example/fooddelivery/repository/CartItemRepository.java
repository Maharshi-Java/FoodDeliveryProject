package com.example.fooddelivery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fooddelivery.entity.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

}
