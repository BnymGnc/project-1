package com.example.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.entity.Role;
import com.example.repository.RoleRepository;

@Service
public class RoleService {
	@Autowired
	private RoleRepository roleRepository;
	
	public Role saveRole(@RequestBody Role role) { 
		return roleRepository.save(role);
	};
	  public List<Role> allRole() {
	        List<Role> roleList= roleRepository.findAll();
	        return roleList;
	    }
	    
	    public Role  getRoleById( Integer id) {
	    	 Optional <Role> optional= roleRepository.findById(id);
	    	 if(optional.isPresent()) {
	        return optional.get();
	        }else {
	        	return null;
	        	}
	    }
	    public void deleteRole( Integer id) {
	    	Role role=getRoleById(id);
	   	if(role!=null) {
	   		roleRepository.delete(role);
	    }}

	    
	    public Role updateRole(Integer id, Role updateRole) {
	    	Role role = getRoleById(id);
	        if (role != null) {
	            role.setName(updateRole.getName());
	            
	            return roleRepository.save(role);
	        }
	        return null;
	    }
	    
	   	
	    }