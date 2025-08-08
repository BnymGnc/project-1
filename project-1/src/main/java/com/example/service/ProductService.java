package com.example.service;

import com.example.entity.Product;
import com.example.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> allProduct() {
        List<Product> productList= productRepository.findAll();
        return productList;
    }
    public Product getProductById( Integer id) {
    	 Optional <Product> optional= productRepository.findById(id);
    	 if(optional.isPresent()) {
        return optional.get();
        }else {
        	return null;
        	}
    }
    public void deleteProduct( Integer id) {
   	Product product=getProductById(id);
   	if(product!=null) {
   		productRepository.delete(product);
    }}
   	
    public Product updateProduct(Integer id, Product updateProduct) {
        Product product = getProductById(id);
        if (product != null) {
            product.setName(updateProduct.getName());
            product.setPrice(updateProduct.getPrice());
            product.setExplanation(updateProduct.getExplanation());
            product.setImageUrl(updateProduct.getImageUrl());
            product.setCategory(updateProduct.getCategory());
            
            return productRepository.save(product);
        }
        return null;
    }
    
   	
    }
      
