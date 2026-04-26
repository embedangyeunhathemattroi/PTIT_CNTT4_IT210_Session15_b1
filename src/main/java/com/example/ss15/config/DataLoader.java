package com.example.ss15.config;

import com.example.ss15.entity.Product;
import com.example.ss15.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(ProductRepository repo) {
        return args -> {

            repo.save(new Product("iPhone 11", "Điện thoại", 10000000.0, 5)); // phải hiển thị
            repo.save(new Product("Samsung A50", "Điện thoại", 9000000.0, 0)); // bị loại
            repo.save(new Product("Xiaomi", "Điện thoại", 8000000.0, 10)); // hiển thị
        };
    }
}