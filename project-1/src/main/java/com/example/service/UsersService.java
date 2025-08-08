package com.example.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;


import com.example.entity.Users;
import com.example.repository.UsersRepository;

@Service
public class UsersService {
	@Autowired
	private UsersRepository usersRepository;
	
	public Users saveUsers(@RequestBody Users users) { 
		return usersRepository.save(users);
	};
	  public List<Users> allUsers() {
	        List<Users> usersList= usersRepository.findAll();
	        return usersList;
	    }
	    
	    public Users  getUsersById( Integer id) {
	    	 Optional <Users> optional= usersRepository.findById(id);
	    	 if(optional.isPresent()) {
	        return optional.get();
	        }else {
	        	return null;
	        	}
	    }
	    public void deleteUsers( Integer id) {
	    	Users users=getUsersById(id);
	   	if(users!=null) {
	   		usersRepository.delete(users);
	    }}

	    
	    public Users updateUsers(Integer id, Users updateUsers) {
	    	Users users = getUsersById(id);
	        if (users != null) {
	            users.setUsername(updateUsers.getUsername());
	            users.setEmail(updateUsers.getEmail());
	            users.setPassword(updateUsers.getPassword());
	            
	            
	            return usersRepository.save(users);
	        }
	        return null;
	    }
	    
}
