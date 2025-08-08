package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.example.entity.Users;
import com.example.service.UsersService;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/users")
public class  UsersController {
	@Autowired
	private UsersService usersService;
	
	@PostMapping("/save")
	public Users saveUsers(@RequestBody Users users) { 
		return usersService.saveUsers(users);
	};
	@GetMapping("/allUsers")
    public List< Users > Users() {
        return usersService.allUsers();
    }
    
    @GetMapping("/getby/{id}")
    public Users getUsersById(@PathVariable() Integer id) {
        return usersService.getUsersById(id);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteUsers(@PathVariable() Integer id) {
    	usersService.deleteUsers(id);
    }
    @PutMapping("/update/{id}")
    public Users updateUsers(@PathVariable()  Integer id, @RequestBody Users updateUsers) {
    	return usersService.updateUsers(id, updateUsers);
    }
}
