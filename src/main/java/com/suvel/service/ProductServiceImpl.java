package com.suvel.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.suvel.binding.Product;
import com.suvel.repo.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{

	
	@Autowired
	private ProductRepository productRepo;
	
	
	@Override
	public String addProduct(Product product) {
		productRepo.save(product);
		   
		return "Success";
	}

	@Override
	public Product getProductById(Integer id) {
		Optional<Product> pro = productRepo.findById(id);
		if(pro.isPresent()) {
			return pro.get();
		}
		return null;
	}

	@Override
	public List<Product> getAllProduct() {
		
                List<Product> proList = productRepo.findAll();
		return proList;
	}

	@Override
	public String deleteProductById(Integer id) {
		
		if(productRepo.findById(id).isPresent()) {
			productRepo.deleteById(id);
			return "Product Deleted Successfully";
		}
		
		return "Product Not Found";
	}

	
}
