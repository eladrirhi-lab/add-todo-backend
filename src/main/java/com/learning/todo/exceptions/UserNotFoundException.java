package com.learning.todo.exceptions;

public class UserNotFoundException extends RuntimeException {
	public UserNotFoundException(Integer id) {
		// TODO Auto-generated constructor stub
		super("User not found with ID: " + id);
	}
}
