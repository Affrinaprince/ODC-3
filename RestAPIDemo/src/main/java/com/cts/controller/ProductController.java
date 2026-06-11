package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.model.Product;
import com.cts.repository.ProductRepository;
import com.cts.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService productService;
	
	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}
	@PostMapping
	public ResponseEntity<Product> saveProduct(@RequestBody Product product){
		return ResponseEntity.status(201).body(productService.saveProduct(product));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable Integer id){
		Product product = productService.getProduct(id);
		if(product == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(product);
	}
	@GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
 
        return ResponseEntity.ok(
                productService.getAllProducts()
        );
    }
 
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Integer id,
            @RequestBody Product product) {
 
        Product existing =
                productService.getProduct(id);
 
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
 
        product.setProductid(id);
 
        return ResponseEntity.ok(
                productService.updateProduct(product)
        );
    }
 
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Integer id) {
 
        Product existing =
                productService.getProduct(id);
 
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
 
        productService.deleteProduct(id);
 
        return ResponseEntity.ok(
                "Product Deleted Successfully"
        );
    }
    @GetMapping("{productname}")
    public List<Product> findByProductName(@PathVariable String productname){
		return productService.findByProductname(productname);
	}
	public List<Product> searchByName(String productname){
		return productService.findByProductname(productname);
	}
}

