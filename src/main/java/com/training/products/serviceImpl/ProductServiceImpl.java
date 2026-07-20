package com.training.products.serviceImpl;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.training.products.models.Product;
import com.training.products.repositories.ProductRepository;
import com.training.products.services.ProductService;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	ProductRepository productRepository;
	
	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return this.productRepository.findAll();
	}

	@Override
	public Product getProductById(int id) {
		// TODO Auto-generated method stub
		Optional<Product> foundProduct = this.productRepository.findById(id); 
		return foundProduct.isPresent() ? foundProduct.get() : null;
	}

	@Override
	public Product insertProduct(Product newProduct) {
		// TODO Auto-generated method stub
		Product createdProduct = this.productRepository.save(newProduct);
		return createdProduct;
	}

	@Override
	public Product updateProduct(int id, Map<String, String> newProduct) {
		// TODO Auto-generated method stub
		return productRepository.findById(id)
	            .map(Product -> {

	                newProduct.forEach((key, value) -> {
	                    switch (key) {
	                        case "name":
	                            Product.setName(value);
	                            break;
	                        case "type":
	                            Product.setTypeString(value);
	                            break;
	                        case "price":
	                            Product.setQuantity(Integer.parseInt(value));
	                            break;
	                    }
	                });

	                return productRepository.save(Product);
	            })
	            .orElse(null);
	}

	@Override
	public String deleteProductById(int id) {
		// TODO Auto-generated method stub
		if(this.productRepository.existsById(id)) {
			this.productRepository.deleteById(id);
			return "Product deleted successfully!!";
		}
		return "Product with "+id+ " not found!!";
	}

}
