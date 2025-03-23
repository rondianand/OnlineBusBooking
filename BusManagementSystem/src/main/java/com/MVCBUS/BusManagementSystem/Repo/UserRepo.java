package com.MVCBUS.BusManagementSystem.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.MVCBUS.BusManagementSystem.Entity.User;

public interface UserRepo extends JpaRepository<User,Long> {
	
	Optional<User> findByUsernameAndPassword(String username, String password);


}