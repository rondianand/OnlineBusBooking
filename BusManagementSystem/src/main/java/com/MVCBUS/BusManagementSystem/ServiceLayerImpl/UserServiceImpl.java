package com.MVCBUS.BusManagementSystem.ServiceLayerImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MVCBUS.BusManagementSystem.Entity.User;
import com.MVCBUS.BusManagementSystem.Repo.UserRepo;
import com.MVCBUS.BusManagementSystem.Service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepo ur;
	
	private UserRepo urep;

	@Override
	public User createReg(User user) {
		
		return ur.save(user);
		
		
	}
	public  Optional<User> findByUsernameAndPassword(String username, String password) {
	        return urep.findByUsernameAndPassword(username, password);
	    }

}
