package com.javacode.tp3_java.repository;

import com.javacode.tp3_java.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
