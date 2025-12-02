package com.learning.todo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learning.todo.models.Todo;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Integer> {

}
