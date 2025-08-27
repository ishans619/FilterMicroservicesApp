package com.example.FilterMicroservices.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.FilterMicroservices.model.Product;
import com.example.FilterMicroservices.repository.ProductRepo;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepo repo;
	
	public Product createProduct(Product prod) {
		return repo.save(prod);
	}
	
	public List<Product> getAllByRange(Double initialRange, Double finalRange){
		List<Product> allProducts = repo.findAll();
		//List<Product> findByPriceBetween(Double initial, Double final) --> use it in repo
		List<Product> resList = new ArrayList<>();
		for(Product prod : allProducts) {
			if(prod.getPrice() >= initialRange && prod.getPrice() <= finalRange) {
				resList.add(prod);
			}
		}
		return resList;
	}
	
	public List<Product> getAllByPrice(){
		List<Product> allProd = repo.findAll(Sort.by(Sort.Direction.ASC, "price"));
		return allProd;
	}

}
