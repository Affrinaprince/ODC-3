package com.cts.repository;

import java.util.ArrayList;
import java.util.List;
import com.cts.model.Product;
import org.springframework.stereotype.Repository;


@Repository
public class ProductRepository {
	private List<Product> productlist = new ArrayList<>();
	public String addProduct(Product product) {
		productlist.add(product);
		return "Product added";
	}
	
	public String deleteProduct(int id) {
	     productlist.removeIf(p-> p.getProductid() == (id));
		return "Product Deleted";
	}
	public List<Product> getAllProducts(){
		return productlist;
	}
}
