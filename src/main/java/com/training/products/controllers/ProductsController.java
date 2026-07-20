package com.training.products.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.training.products.models.Product;
import com.training.products.services.ProductService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductsController {
	
	@Autowired
	private ProductService productService;
	
	@GetMapping()
	public List<Product> getAllProducts() {
		return this.productService.getAllProducts();
	}

	@GetMapping("/{id}")
	public Product getProductById(@PathVariable int id){
		return this.productService.getProductById(id);
	}

	@PostMapping("")
	public Product insert(@Valid @ModelAttribute Product product) {
		this.productService.insertProduct(product);
		return product;
	}
	
	@PatchMapping("/{id}")
	public Product updateById(@PathVariable int id, @RequestParam Map<String, String> newProduct) {
		return this.productService.updateProduct(id, newProduct);
	}
	
	@DeleteMapping("/{id}")
	public void deleteById(@PathVariable int id) {
		System.out.println(this.productService.deleteProductById(id));
	}
	
}
