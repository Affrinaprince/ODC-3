package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.model.Product;
import com.cts.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	public String addProduct(Product product) {
		productRepository.addProduct(product);
		return "ADDEDD";
	}
	public List<Product> getProducts(){
		return productRepository.getAllProducts();
	}
	public String deleteProduct(int id) {
		return productRepository.deleteProduct(id);
	}
}
