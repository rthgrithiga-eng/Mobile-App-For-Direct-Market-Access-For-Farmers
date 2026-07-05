package com.farmer.farmermarket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.farmer.farmermarket.entity.Product;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByProductNameContainingIgnoreCase(String productName);

}