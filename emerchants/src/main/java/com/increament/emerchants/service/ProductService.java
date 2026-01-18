package com.increament.emerchants.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.increament.emerchants.entity.Product;
import com.increament.emerchants.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    // public ProductService(ProductRepository productRepository) {
    //     this.productRepository = productRepository;
    // }

    public List<Product> getAll() { return productRepository.findAll(); }
    public Product save(Product product) { return productRepository.save(product); }
    public Product getById(Long id) { return productRepository.findById(id).orElse(null); }
    public void delete(Long id) { productRepository.deleteById(id); }

    // public Product saveProduct(Product product) {
    //     try {
    //         return productRepository.save(product);
    //     } catch (Exception e) {
    //         throw new RuntimeException("Failed to save product: " + e.getMessage());
    //     }
    // }

    // public List<Product> fetchAllProducts() {
    //     try {
    //         return productRepository.findAll();
    //     } catch (Exception e) {
    //         throw new RuntimeException("Failed to fetch all products: " + e.getMessage());
    //     }
    // }

}