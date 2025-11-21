package com.example.fooddelivery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fooddelivery.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
