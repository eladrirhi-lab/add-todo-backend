package com.learning.todo.services;

import org.springframework.stereotype.Service;

import com.learning.todo.dtos.LoginRequest;
import com.learning.todo.utils.JwtUtil;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LoginService {
	private JwtUtil jwtUtil;
	
	public String createToken(LoginRequest request) {
		return jwtUtil.generateToken(request.getUsername());
	}
}
