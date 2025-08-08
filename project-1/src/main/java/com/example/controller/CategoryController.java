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

import com.example.entity.Category;

import com.example.service.CategoryService;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/category")
public class CategoryController {
	@Autowired
	private CategoryService categoryService;
	@PostMapping("/save")
	public Category saveCategory(@RequestBody Category category) { 
		return categoryService.saveCategory(category);
	};
	@GetMapping("/allCategory")
    public List<Category> allCategory( ) {
        return categoryService.allCategory();
    }
    
    @GetMapping("/getby/{id}")
    public Category getCategoryById(@PathVariable() Integer id) {
        return categoryService.getCategoryById(id);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteCategory(@PathVariable() Integer id) {
    	categoryService.deleteCategory(id);
    }
    @PutMapping("/update/{id}")
    public Category updateCategory(@PathVariable()  Integer id, @RequestBody Category updateCategory) {
    	return categoryService.updateCategory(id, updateCategory);
    }

}
