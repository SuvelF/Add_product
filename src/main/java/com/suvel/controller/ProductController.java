package com.suvel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.suvel.binding.Product;
import com.suvel.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	private ProductService proService;
	
	@PostMapping("/addproduct")
	public ResponseEntity<String> saveProduct(@RequestBody Product product){
		String status = proService.addProduct(product);
	   return new ResponseEntity<String>(status, HttpStatus.OK);
	}
	
	@GetMapping("/getProduct/{pId}")
	public ResponseEntity<Product> getProductById(@PathVariable Integer pId){
		Product pro = proService.getProductById(pId);
	  return new ResponseEntity<Product>(pro, HttpStatus.OK);
	}
	
	@GetMapping("/getallProducts")
	public ResponseEntity<List<Product>> getAllProducts(){
		List<Product> proList = proService.getAllProduct();
	 return new ResponseEntity<List<Product>>(proList, HttpStatus.OK); 
	}
	
	@DeleteMapping("/deletePro/{pId}")
	public ResponseEntity<String> deleteProdctById(@PathVariable Integer pId){
		String status = proService.deleteProductById(pId);
	
		return new ResponseEntity<String>(status, HttpStatus.OK);
		
	}
	
	
}
