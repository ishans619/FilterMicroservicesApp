package com.example.FilterMicroservices.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "product")
public class Product {
	
	@Id
	private String barcode;
	private String item;
	private String category;
	private Double price;
	private Integer discount;
	private Integer available;
	
	
	public Product() {
		super();
	}


	public Product(String barcode, String item, String category, Double price, Integer discount, Integer available) {
		super();
		this.barcode = barcode;
		this.item = item;
		this.category = category;
		this.price = price;
		this.discount = discount;
		this.available = available;
	}


	public String getBarcode() {
		return barcode;
	}


	public void setBarcode(String barcode) {
		this.barcode = barcode;
	}


	public String getItem() {
		return item;
	}


	public void setItem(String item) {
		this.item = item;
	}


	public String getCategory() {
		return category;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public Double getPrice() {
		return price;
	}


	public void setPrice(Double price) {
		this.price = price;
	}


	public Integer getDiscount() {
		return discount;
	}


	public void setDiscount(Integer discount) {
		this.discount = discount;
	}


	public Integer getAvailable() {
		return available;
	}


	public void setAvailable(Integer available) {
		this.available = available;
	}

}
