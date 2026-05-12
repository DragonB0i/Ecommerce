package com.example.product_api.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data
public class User {
    @Id
    private String id;
    private String username;
    private String email;
    private String password;

    // --- THIS IS THE NEW FEATURE ---
    // Each user document in MongoDB will now have a 'cart' array.
    private List<CartItem> cart = new ArrayList<>();
}

