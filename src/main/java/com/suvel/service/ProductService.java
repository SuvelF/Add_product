package com.suvel.service;

import java.util.List;

import com.suvel.binding.Product;

public interface ProductService {

	public String addProduct(Product product);
	
	public Product getProductById(Integer id);
	
	public List<Product> getAllProduct();
	
	public String deleteProductById(Integer id);
	
	
	
	
}
