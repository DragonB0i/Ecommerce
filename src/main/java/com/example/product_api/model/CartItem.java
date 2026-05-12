package com.example.product_api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private String productId;
    private String productName;
    private double price;
    private String imageUrl;
    private int quantity;

    // --- NEWLY ADDED FIELDS TO MATCH THE CONSTRUCTOR CALL ---
    private String brand;
    private int countInStock;
}

