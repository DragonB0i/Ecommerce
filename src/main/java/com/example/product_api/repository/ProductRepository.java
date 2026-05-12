package com.example.product_api.repository;

import com.example.product_api.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    List<Product> findByNameContainingIgnoreCase(String name);
    // --- NEW METHODS ---
    List<Product> findByCategory(String category);
    List<Product> findByTopDealIsTrue();
}

