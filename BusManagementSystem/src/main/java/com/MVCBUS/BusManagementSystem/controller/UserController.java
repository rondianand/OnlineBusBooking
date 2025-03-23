package com.MVCBUS.BusManagementSystem.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MVCBUS.BusManagementSystem.Entity.User;
import com.MVCBUS.BusManagementSystem.Repo.UserRepo;
import com.MVCBUS.BusManagementSystem.Service.UserService;
import com.MVCBUS.BusManagementSystem.ServiceLayerImpl.UserServiceImpl;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class UserController {
	
	@Autowired
	private UserService uSer;
	
	@Autowired
	private UserRepo repo;
	
	 @PostMapping("/register")
	    public ResponseEntity<User> creReg(@RequestBody User us) {
	        // Use service to save the user
	        User savedUser = uSer.createReg(us);
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	    }
	 
	 @PostMapping("/login")
	    public ResponseEntity<?> loginUser(@RequestBody User user) {
	        Optional<User> foundUser = repo.findByUsernameAndPassword(user.getUsername(), user.getPassword());

	        if (foundUser.isPresent()) {
	            User loggedInUser = foundUser.get();
	            return ResponseEntity.ok(loggedInUser.getRole()); // Returns "USER" or "ADMIN"
	        } else {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	        }
	    }


}
