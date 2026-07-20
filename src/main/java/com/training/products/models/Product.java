package com.training.products.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;

@Entity(name = "products")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(nullable = false)
	@Size(min = 2, max = 25)
	private String name;
	
	@Column(nullable = false)
	private String typeString;

	@Column(nullable = false)
	@Size(min = 0)
	private int quantity;

	public Product() {
	}
	
	public Product(int id, @Size(min = 2, max = 25) String name, String typeString, @Size(min = 0) int quantity) {
		super();
		this.id = id;
		this.name = name;
		this.typeString = typeString;
		this.quantity = quantity;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTypeString() {
		return typeString;
	}

	public void setTypeString(String typeString) {
		this.typeString = typeString;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", typeString=" + typeString + ", quantity=" + quantity + "]";
	}
	
	
	
}
