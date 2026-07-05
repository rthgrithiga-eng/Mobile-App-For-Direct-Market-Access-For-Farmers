package com.farmer.farmermarket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farmer.farmermarket.entity.Product;
import com.farmer.farmermarket.repository.ProductRepository;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

        public Product saveProduct(Product product) {
        return productRepository.save(product);
    }


    public List<Product> getAllProducts() {
    return productRepository.findAll();
    }
    public List<Product> searchProducts(String productName) {
    return productRepository.findByProductNameContainingIgnoreCase(productName);
}

    
}
    

