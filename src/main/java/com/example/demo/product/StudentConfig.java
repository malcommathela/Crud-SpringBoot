package com.example.demo.product;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;

@Configuration
public class StudentConfig {

    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository) {
        return args -> {
            Product Iphone = new Product(
                    "Iphone",
                    "Phone",
                    1023.45,
                    2,
                    "Electronics"
            );
            productRepository.saveAll(
                    List.of(Iphone)
            );
        };
    }
}
