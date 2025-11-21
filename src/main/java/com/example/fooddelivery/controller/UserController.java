package com.example.fooddelivery.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.fooddelivery.dto.UserDto;
import com.example.fooddelivery.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/new")
	public ResponseEntity<UserDto> addUser(@RequestBody UserDto userDto) {
		UserDto savedUser = userService.addUser(userDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {

		UserDto updatedUser = userService.updateUser(id, userDto);
		return ResponseEntity.ok(updatedUser);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id) {

		 boolean deleted = userService.deleteUser(id);

		
		  if (deleted) { return ResponseEntity .status(HttpStatus.OK)
		  .body("User deleted successfully."); }
		  
		  return ResponseEntity .status(HttpStatus.NOT_FOUND) .body("User not found.");
		  
		 

	}

	@GetMapping
	public ResponseEntity<List<UserDto>> getAllUsers() {

		List<UserDto> usersDtos = userService.getAllUsers();

		if (usersDtos.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}

		return ResponseEntity.ok(usersDtos);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getUserByID(@PathVariable Long id){
	
		try {
	        UserDto userDto = userService.getUserById(id);
	        return ResponseEntity.ok(userDto);

	    } catch (RuntimeException ex) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Not Found");
	    }
	}
	

}
