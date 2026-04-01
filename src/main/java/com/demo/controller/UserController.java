package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.User;
import com.demo.repository.UserRepository;

@RestController
@CrossOrigin("http://localhost:5173/")
public class UserController {

	@Autowired
	private UserRepository userrepository;
	
	@PostMapping("/user")
	User newUser(@RequestBody User newUser) {
		return userrepository.save(newUser);
	}
	
	@GetMapping("/users")
	List<User> getAllUsers(){
		return userrepository.findAll();
	}
}
