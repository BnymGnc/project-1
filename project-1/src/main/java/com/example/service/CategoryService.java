package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Category;
import com.example.repository.CategoryRepository;




@Service
public class CategoryService {
	    @Autowired
	    private CategoryRepository categoryRepository;

	    public Category saveCategory(Category category) {
	        return categoryRepository.save(category);
	    }
	    
	    public List<Category> allCategory() {
	        List<Category> categoryList= categoryRepository.findAll();
	        return categoryList;
	    }
	     
	    public Category  getCategoryById( Integer id) {
	    	 Optional <Category> optional= categoryRepository.findById(id);
	    	  if(optional.isPresent()) {
	    	        return optional.get();
	         }else {
	         	return null;
	         	}
	    	 
	    }
	    public void deleteCategory( Integer id) {
	    	Category category=getCategoryById(id);
	   	if(category!=null) {
	   		categoryRepository.delete(category);
	    }}

	    
	    public Category updateCategory(Integer id, Category updateCategory) {
	    	Category category = getCategoryById(id);
	        if (category != null) {
	        	category.setName(updateCategory.getName());
	            
	            return categoryRepository.save(category);
	        }
	        return null;
	    }
	    
	   	
	    }
	    


