package com.example.exceptionhandling.repository;

import com.example.exceptionhandling.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
