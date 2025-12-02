package com.learning.todo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.todo.dtos.LoginRequest;
import com.learning.todo.dtos.UserRequest;
import com.learning.todo.models.UserEntity;
import com.learning.todo.repositories.UserRepository;
import com.learning.todo.services.UserService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("users")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class Users {

	private UserService userService;
	
	@GetMapping
	public List<UserEntity> users() {
		return userService.getUsers();
	}
	
	@DeleteMapping("/{id}")
	public Boolean deleteuser(@PathVariable Integer id) {
		 return userService.deleteUser(id);
	}
	
	@PostMapping
	public UserEntity createUser(@RequestBody UserRequest request) {
		return userService.addUser(request);
	}
	
	@GetMapping("/{id}")
	public UserEntity getUserById(@PathVariable Integer id) {
		return userService.getUser(id);
	}
	
}
