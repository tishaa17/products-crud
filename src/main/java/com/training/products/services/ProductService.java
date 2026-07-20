package com.training.products.services;

import java.util.List;
import java.util.Map;

import com.training.products.models.Product;


public interface ProductService {
public List<Product> getAllProducts();
	
	public Product getProductById(int id);
	
	public Product insertProduct(Product newProduct);
	
	public Product updateProduct(int id, Map<String, String> newProduct);
	
	public String deleteProductById(int id);
}
