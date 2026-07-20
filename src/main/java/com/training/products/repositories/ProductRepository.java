package com.training.products.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.training.products.models.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{
	
}
