package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService service;
	
	@PostMapping("/save")// http://localhost:1009/product
	public String createProduct(@RequestBody Product product) {
		return service.saveProduct(product);
	}
	@PutMapping("/update")
	public String updateProduct(@RequestBody Product product) {
		return service.updateProduct(product);
	}
	@DeleteMapping("/delete/{id}")
	public String deleteProduct(@PathVariable("id") int productId) {
		return service.deleteProduct(productId);
	}

	@GetMapping("/fetch/{productId}") 
	public Product getProduct(@PathVariable int productId) {
		return service.getProductId(productId);
	}

	@GetMapping("/fetchAll") 
	public List<Product> getEmployee() {
		return service.getAllProducts();
	}

	@GetMapping("/fetchAllByCategeroy/{productCategory}") 
	public List<Product> getAllEmployeesByDesg(@PathVariable String productCategory) {
	    return service.getProductsByCategory(productCategory);
	}

	@GetMapping("/fetchAllBetween") 	public List<Product> getAllEmployees(@RequestParam("price1") int initialSal, @RequestParam("price2") int finalSal) {
		return service.getAllProductsBetweenPrices(initialSal, finalSal);
	}

}
