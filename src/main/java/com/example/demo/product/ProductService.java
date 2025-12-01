package com.example.demo.product;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
       return productRepository.findAll(); //Returns a list of products
    }

    public void addNewProduct(Product product) {
        Optional<Product>productByName = productRepository.findByName(product.getName());
        if (productByName.isPresent()) {
            throw new IllegalArgumentException("Product already exists");
        }
        productRepository.save(product);

    }

    public void deleteProduct(Long id) {
        boolean exists = productRepository.existsById(id);
        if (!exists) {
            throw new IllegalArgumentException("Product does not exist");
        }
        productRepository.deleteById(id);


    }

    @Transactional
    public void updateProduct(Long id, String name,String description) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product does not exist"));

        if (name!=null && !Objects.equals(product.getName(),name)) {
            product.setName(name);
        }

        if (description!=null && !Objects.equals(product.getDescription(),description)) {
            product.setDescription(description);
        }


    }
}
