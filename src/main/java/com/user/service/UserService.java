package com.user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import com.user.exceptionhandler.UserNotFoundException;
import com.user.model.User;
import com.user.repo.UserRepository;

@Service
public class UserService {

	@Autowired
	public UserRepository userrepository;
	
	public List<User> getAllUsers(){
		return userrepository.findAll();
	}
	
	public User createUser(User user) {
		 user.setId(null);
		return userrepository.save(user);
		
	}
	public User getUserById(Long id) {
        return userrepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }
	
	public void deleteUser(Long id) {
		userrepository.deleteById(id);
		
	}
	
	
}
