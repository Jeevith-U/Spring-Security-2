package com.jsp.BookMyTicketsAPI.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.BookMyTicketsAPI.entity.User;
import com.jsp.BookMyTicketsAPI.servcie.UserService;
import com.jsp.BookMyTicketsAPI.util.ResponseStructure;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService ;
	
	@PostMapping("users")
	public ResponseEntity<ResponseStructure<User>> saveUser(@RequestBody User user) {
		
		return userService.validateUserToSave(user) ;
	}
	
	@GetMapping("users/{id}")
	public ResponseEntity<ResponseStructure<User>> findUserById(@PathVariable int id) {
		return userService.findUserById(id) ;
	}
	
	@PutMapping("users/{id}")
	public ResponseEntity<ResponseStructure<User>> updateUserById(@PathVariable int id, 
			                                                        @RequestBody User user) {
		
		return userService.updateUserById(id, user) ;
	}
	
	@DeleteMapping("users/{id}")
	public ResponseEntity<ResponseStructure<User>> deleteUserById(@PathVariable int id) {
		return userService.deleteUserById(id) ;
	}
	
}
