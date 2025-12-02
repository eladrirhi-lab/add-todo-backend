package com.learning.todo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.learning.todo.models.Role;
import com.learning.todo.models.UserEntity;
import com.learning.todo.repositories.UserRepository;

import lombok.AllArgsConstructor;

@SpringBootApplication
@AllArgsConstructor
public class TodoApplication {
	public static void main(String[] args) {
		SpringApplication.run(TodoApplication.class, args);
	}

	/*
	private UserRepository userRepository;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		UserEntity entity = new UserEntity();
		entity.setPassword("123");
		entity.setUsername("admin");
		entity.setRole(Role.ADMIN);
		
		userRepository.save(entity);
	}

	*/
}


