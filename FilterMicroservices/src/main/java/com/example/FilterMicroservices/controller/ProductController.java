package com.example.FilterMicroservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.FilterMicroservices.model.Product;
import com.example.FilterMicroservices.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@PostMapping
	public ResponseEntity<Product> create(@RequestBody Product product){
		Product prod = service.createProduct(product);
		return ResponseEntity.status(HttpStatus.CREATED).body(prod);
	}
	
	@GetMapping("/byRange")
	public ResponseEntity<List<Product>> getAll1(@RequestParam Double initialRange, @RequestParam Double finalRange){
		List<Product> allProd = service.getAllByRange(initialRange, finalRange);
		return ResponseEntity.ok(allProd);
	}
	
	@GetMapping
	public ResponseEntity<List<Product>> getAll2(){
		List<Product> allProd = service.getAllByPrice();
		return ResponseEntity.ok(allProd);
	}

}
