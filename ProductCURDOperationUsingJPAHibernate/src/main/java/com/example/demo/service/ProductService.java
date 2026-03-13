package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Product;

public interface ProductService {
	public abstract String saveProduct(Product product); // persist()
	 
	public abstract String updateProduct(Product product); // merge()
 
	public abstract String deleteProduct(int productId); // remove()
	
	public abstract Product getProductId(int productId); // find
 
	public abstract List<Product> getAllProducts(); // createQuery("query")
 
	public abstract List<Product> getProductsByCategory(String productCategory);
 
	public abstract List<Product> getAllProductsBetweenPrices(int initialPrice, int finalPrice);
	
	
}
