package com.learning.todo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.learning.todo.models.Todo;
import com.learning.todo.services.Todoservice;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/todos")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class todo {
	
	private Todoservice todoservice;
	
	@GetMapping("")
	public List<Todo> getTodos() {
		return todoservice.getTodos();
	}
	
	@PostMapping("")
	public Todo addTodo(@RequestBody Todo todo) {
		return todoservice.addTodo(todo);
	}
	
	@GetMapping("/{id}")
	public Todo getTodo(@PathVariable Integer id) {
		return todoservice.getTodo(id);
	}
	
	
	@PutMapping("/{id}")
	public Todo updateTodo(@PathVariable Integer id, @RequestBody Todo todo) {
		return todoservice.updateTodo(id, todo);
	}
	
	@DeleteMapping("/{id}")
	public Boolean deleteTodo(@PathVariable Integer id) {
		 todoservice.deleteTodo(id);
		 
		 return true;
	}
}
