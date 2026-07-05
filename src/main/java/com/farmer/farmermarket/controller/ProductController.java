package com.farmer.farmermarket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.farmer.farmermarket.entity.Product;
import com.farmer.farmermarket.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/add-product")
    public String showProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    @PostMapping("/add-product")
    public String saveProduct(Product product) {
        productService.saveProduct(product);
        return "dashboard";
    }

    @GetMapping("/view-products")
public String viewProducts(Model model) {
    model.addAttribute("products", productService.getAllProducts());
    return "view-products";
    }
    @GetMapping("/search")
public String searchProducts(String productName, Model model) {

    model.addAttribute("products",
            productService.searchProducts(productName));

    return "view-products";
    
}
}
