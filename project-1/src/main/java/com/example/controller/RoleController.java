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


import com.example.entity.Role;
import com.example.service.RoleService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/role")
public class RoleController {
	@Autowired
	private RoleService roleService;

	@PostMapping("/save")
	public Role saveRole(@RequestBody Role role) { 
		return roleService.saveRole(role);
	};
	@GetMapping("/allRole")
    public List<Role> allRole( ) {
        return roleService.allRole();
    }
    
    @GetMapping("/getby/{id}")
    public Role getRoleById(@PathVariable() Integer id) {
        return roleService.getRoleById(id);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteRole(@PathVariable() Integer id) {
    	roleService.deleteRole(id);
    }
    @PutMapping("/update/{id}")
    public Role updateRole(@PathVariable()  Integer id, @RequestBody Role updateRole) {
    	return roleService.updateRole(id, updateRole);
    }
}
