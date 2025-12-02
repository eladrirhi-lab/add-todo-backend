package com.learning.todo.controllers;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning.todo.dtos.LoginRequest;
import com.learning.todo.services.LoginService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("login")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class Login {

	private LoginService loginService;
	private AuthenticationManager authmanager;
	
	@PostMapping
	public String login(@RequestBody LoginRequest loginRequest) {
		try {
			authmanager.authenticate(new 
				 UsernamePasswordAuthenticationToken(
						 loginRequest.getUsername(), 
						 loginRequest.getPassword())
				 );
		} catch (Exception e) {
			return e.getMessage();
		}
		return loginService.createToken(loginRequest);
	}
}
