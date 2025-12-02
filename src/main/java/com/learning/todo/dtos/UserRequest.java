package com.learning.todo.dtos;

import com.learning.todo.models.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {
	private String username;
	private String password;
	private Role role;
}
