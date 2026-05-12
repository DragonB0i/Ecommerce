package com.example.product_api.repository;

import com.example.product_api.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional; // Make sure this import is present

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    // This finds a user by their email address (for registration).
    Optional<User> findByEmail(String email);

    // This is the new method that finds a user by their username (for cart, etc.).
    Optional<User> findByUsername(String username);
}

