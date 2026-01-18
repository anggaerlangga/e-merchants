package com.increament.emerchants.controller;

import org.springframework.web.bind.annotation.RestController;

import com.increament.emerchants.entity.Product;
import com.increament.emerchants.service.ProductService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1")
public class ProductController {

    @Autowired
    private ProductService product;

    public ProductController(ProductService productService) {
        this.product = productService;
    }

    @GetMapping("/products")
    public List<Product> list() { 
        return product.getAll(); 
    }
   
    

     // Create a new product
    // @PostMapping("/product")
    // public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
    //     Product savedProduct = product.saveProduct(product);
    //     return ResponseEntity.ok(savedProduct);
    // }

    // Get a product by ID
    // @GetMapping("/product/{id}")
    // public ResponseEntity<Product> getProductById(@PathVariable Long id) {
    //     Optional<Product> productOptional = product.fetchProductById(id);
    //     return productOptional.map(ResponseEntity::ok)
    //             .orElseGet(() -> ResponseEntity.notFound().build());
    // }
    
    
    
}
