package com.example.ss15.controller;



import com.example.ss15.entity.Product;
import com.example.ss15.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // API test: /products/filter?category=Điện thoại&price=10000000
    @GetMapping("/filter")
    public List<Product> filter(
            @RequestParam String category,
            @RequestParam Double price
    ) {
        return productService.filterProduct(category, price);
    }
}