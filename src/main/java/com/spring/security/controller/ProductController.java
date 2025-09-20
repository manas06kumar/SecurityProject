package com.spring.security.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	private record Product(Long id, String name, Double price) {}
	
	List<Product> products = new ArrayList<>(List.of(
			new Product(1L, "Laptop", 999.99),
			new Product(2L, "Smartphone", 699.99),
			new Product(3L, "Tablet", 399.99)
			
	));
	
	
	@GetMapping
	public List<Product> getProducts(){
		return products;
	}
	
	
	@PostMapping
	public Product addProduct(Product product) {
		products.add(product);
		return product;
	}

}
