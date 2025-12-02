package com.learning.todo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning.todo.models.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Integer> {
	public UserEntity findUserByUsername(String username);
}
