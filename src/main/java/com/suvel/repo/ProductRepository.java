package com.suvel.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suvel.binding.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{

}
