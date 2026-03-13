package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{
//	saveproduct
//	updateproduct
//	deleteproduct
//	getproductbyid
//	getallproducts
//	getproductsbycategory
//	getallproductsbetweenprices
	
	
	@Query("select p from Product p where p.productCategory=?1")
	public abstract List<Product> getProductsByCategory(String productCategory);
	@Query("select p from Product p where p.productPrice between ?1 and ?2")
	public abstract List<Product> getAllProductsBetweenPrices(int initialPrice, int finalPrice);
	
	
}
