package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{

	@Autowired
	ProductRepository repository;
	@Override
	public String saveProduct(Product product) {
		 
		repository.save(product);
		return "product save successfully";
	}

	@Override
	public String updateProduct(Product product) {
		repository.save(product);
		return "product updated successfully";
		
	}

	@Override
	public String deleteProduct(int productId) {
		 
		repository.deleteById(productId);
		return "product delted";
	}

	@Override
	public Product getProductId(int productId) {
		Optional<Product> optional= repository.findById(productId);
		return optional.get();
	}

	@Override
	public List<Product> getAllProducts() {
		 
		return repository.findAll();
	}

	@Override
	public List<Product> getProductsByCategory(String productCategory) {
		 
		return repository.getProductsByCategory(productCategory);
	}

	@Override
	public List<Product> getAllProductsBetweenPrices(int initialPrice, int finalPrice) {
		 
		return repository.getAllProductsBetweenPrices(initialPrice, finalPrice);
	}
	

}
