package com.example.fooddelivery.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.fooddelivery.dto.UserDto;
import com.example.fooddelivery.entity.User;
import com.example.fooddelivery.repository.UserRepository;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

   
    public UserDto addUser(UserDto userDto) {
        User userEntity = modelMapper.map(userDto, User.class);
        User savedUser = userRepository.save(userEntity);

        return modelMapper.map(savedUser, UserDto.class);
    }

    
    public UserDto updateUser(Long id, UserDto updateUser) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        modelMapper.map(updateUser, existingUser);

        User savedUser = userRepository.save(existingUser);

        return modelMapper.map(savedUser, UserDto.class);
    }

   
    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true; 
        }
        return false; 
    }

    
    public List<UserDto> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());
    }
    
    public UserDto getUserById(Long id) {
    	
    	if(userRepository.existsById(id)) {
    		
    		Optional<User> userOptional=userRepository.findById(id);
    		
    		return modelMapper.map(userOptional.get(), UserDto.class);
    	}
    	else {
    		throw new RuntimeException("User Not Found");
    	}
    }
    
    
    
    
}
