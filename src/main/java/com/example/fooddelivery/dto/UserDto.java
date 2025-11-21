package com.example.fooddelivery.dto;

import com.example.fooddelivery.entity.Role;

import lombok.Data;

@Data
public class UserDto {
	private Long id;
	private String name;
    private String email;
    private String password;
    private Role role;
    private String address;

}
