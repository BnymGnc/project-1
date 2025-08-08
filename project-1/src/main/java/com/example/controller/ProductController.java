package com.example.controller;

import com.example.entity.Product;
import com.example.service.ProductService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/save")
    public Product saveProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }
    @GetMapping("/allProduct")
    public List<Product> allProduct( ) {
        return productService.allProduct();
    }
    
    @GetMapping("/getby/{id}")
    public Product getProductById(@PathVariable() Integer id) {
        return productService.getProductById(id);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable() Integer id) {
         productService.deleteProduct(id);
    }
    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable()  Integer id, @RequestBody Product updateProduct) {
    	return productService.updateProduct(id, updateProduct);
    }

 
}
