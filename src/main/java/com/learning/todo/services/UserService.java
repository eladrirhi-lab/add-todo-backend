package com.learning.todo.services;

import java.util.List;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.learning.todo.dtos.UserRequest;
import com.learning.todo.exceptions.UserNotFoundException;
import com.learning.todo.models.UserEntity;
import com.learning.todo.repositories.UserRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserService implements UserDetailsService  {

	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserEntity userEntity = userRepository.findUserByUsername(username);
		
		if(userEntity == null) {
			 throw new UsernameNotFoundException("Utilisateur non trouvé");
		}
		
		return User.builder()
				.username(username)
				.password("{noop}"+userEntity.getPassword())
				.roles(userEntity.getRole().toString())
				.build();
	}
	
	
	public List<UserEntity> getUsers(){
		return userRepository.findAll();
	}
	
	public UserEntity getUser(Integer id){
		return userRepository.findById(id).orElseThrow( () -> new UserNotFoundException(id));
	}

	public Boolean deleteUser(Integer id) {
		try {
			userRepository.deleteById(id);
			return true;
		} catch (Exception e) {
			return false;
		}
	}
	
	public UserEntity addUser(UserRequest request) {
		UserEntity userentity = new UserEntity();
		userentity.setPassword(request.getPassword());
		userentity.setUsername(request.getUsername());
		userentity.setRole(request.getRole());
		
		return userRepository.save(userentity);
	}
}
