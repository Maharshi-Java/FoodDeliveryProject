package com.example.fooddelivery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fooddelivery.entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

}
