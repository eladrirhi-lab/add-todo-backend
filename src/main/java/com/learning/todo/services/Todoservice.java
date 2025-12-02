package com.learning.todo.services;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.learning.todo.models.Todo;
import com.learning.todo.models.TodoStatus;
import com.learning.todo.repositories.TodoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class Todoservice {
	private TodoRepository todoRepository;
	
	public Todo addTodo(Todo todo) {
		try {
			return todoRepository.save(todo);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("$$$$$$$*************************************");
			System.out.println(e.getMessage());
			return null;
		}
	}
	
		
	public List<Todo> getTodos(){
			
			return todoRepository.findAll();
		}
	
	public Todo getTodo(Integer id){
			
			return todoRepository.findById(id).orElse(null);
	}
	
	public void deleteTodo(Integer id){
		
		try {
			todoRepository.deleteById(id);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("************************deleteTodo******************************");
		}
	}
	
	public Todo updateTodo(Integer id, Todo todo){
		return todoRepository.findById(id).map(existingTodo -> {
			existingTodo.setLabel(todo.getLabel());
			existingTodo.setStatus(todo.getStatus());
			
			return todoRepository.save(existingTodo);
		}).orElseThrow(() -> new RuntimeException("Todo not found with id " + id));
	}
}
