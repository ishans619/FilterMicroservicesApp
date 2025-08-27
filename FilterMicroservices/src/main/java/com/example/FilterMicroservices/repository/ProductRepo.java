package com.example.FilterMicroservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.FilterMicroservices.model.Product;

public interface ProductRepo extends JpaRepository<Product, String> {

}
