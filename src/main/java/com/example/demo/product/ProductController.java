package com.example.demo.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/product")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product>  getAllProducts() {
        return productService.getAllProducts();

    }

    @PostMapping
    public void addProduct(@RequestBody Product product) {
        productService.addNewProduct(product);
    }

    @DeleteMapping(path = "{productId}")
    public void deleteProduct(@PathVariable("productId") Long productid) {
        productService.deleteProduct(productid);
    }

    @PutMapping("{productId}")
    public void updateProduct(@PathVariable("productId") Long productid,
                              @RequestParam(required = false) String name,
                              @RequestParam(required = false) String description) {

        productService.updateProduct(productid, name, description);

    }





}
