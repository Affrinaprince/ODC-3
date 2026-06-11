package com.cts.SpringBoot.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/cts", method = RequestMethod.GET)
public class HomeController {
	
	@GetMapping("/about")
	public String aboutPage() {
		return "About Page";
	}
	
	@RequestMapping("/login")
	public String loginPage() {
		return "Login Page";
	}
	
	@PostMapping("/add")
	public String addProduct() {
		return "Product added";
	}
	
	@DeleteMapping("/delete")
	public String deleteProduct() {
		return "Deleted";
	}
	
	@PutMapping("/update")
	public String updateProduct() {
		return "Modified";
	}
	
}
