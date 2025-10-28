package com.danielglover.controllers;

import com.danielglover.entities.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.danielglover.services.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/test")
    public String test() {
        return "Controller is working!";
    }

    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return productService.findAllProducts();
    }

    @GetMapping("/one")
    public ResponseEntity<Product> getProductById(@RequestParam String productID) {
        Product singleProduct = productService.findProductByID(productID);

        return singleProduct != null
                ? ResponseEntity.ok(singleProduct)
                : ResponseEntity.notFound().build();
    }
}