package com.example.ss15.service;
import com.example.ss15.entity.Product;
import com.example.ss15.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> filterProduct(String category, Double maxPrice) {
        return productRepository
                .findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
                        category,
                        maxPrice,
                        0
                );
    }
}