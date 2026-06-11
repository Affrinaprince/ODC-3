package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.exception.ProductNotFoundException;
import com.cts.model.Product;
import com.cts.repository.ProductRepository;

@Service
public class ProductService {
//	@Autowired
	
	private final ProductRepository productRepository;
	
	
	public ProductService(ProductRepository productRepository) {
	super();
	this.productRepository = productRepository;
    }

	public Product saveProduct(Product product) {
		return productRepository.save(product);
	}
	
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	public Product getProduct(Integer id) {
		return productRepository.findById(id).orElseThrow(()->new ProductNotFoundException("Product not found with id : "+ id));
	}
	
	public Product updateProduct(Product product) {
		return productRepository.save(product);
	}
	public void deleteProduct(Integer id) {
		Product product = productRepository.findById(id).orElseThrow(()-> new ProductNotFoundException("Product not found :" + id));
		productRepository.delete(product);
	}
	public List<Product> findByProductname(String productname){
		return productRepository.findByProductname(productname);
	}
	public List<Product> searchByname(String productname){
		return productRepository.findByProductname(productname);
	}
	
	
}
