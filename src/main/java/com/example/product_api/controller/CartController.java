package com.example.product_api.controller;

import com.example.product_api.model.CartItem;
import com.example.product_api.model.Product;
import com.example.product_api.model.User;
import com.example.product_api.repository.ProductRepository;
import com.example.product_api.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public CartController(UserRepository userRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    public record AddToCartRequest(String productId, int quantity) {}
    // --- NEW DTO for updating quantity ---
    public record UpdateCartRequest(String productId, int quantity) {}

    private User getAuthenticatedUser(HttpSession session) {
        String username = (String) session.getAttribute("LOGGED_IN_USER");
        if (username == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not authenticated");
        }
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));
    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getCart(HttpSession session) {
        try {
            User user = getAuthenticatedUser(session);
            return ResponseEntity.ok(user.getCart());
        } catch (ResponseStatusException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Collections.emptyList());
        }
    }

    @PostMapping("/add")
    public ResponseEntity<List<CartItem>> addToCart(@RequestBody AddToCartRequest request, HttpSession session) {
        User user = getAuthenticatedUser(session);
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        Optional<CartItem> existingItem = user.getCart().stream()
                .filter(item -> item.getProductId().equals(request.productId()))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + request.quantity());
        } else {
            String brand = product.getBrand() != null ? product.getBrand() : "N/A";
            CartItem newItem = new CartItem(
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getImageUrl(),
                    request.quantity(),
                    brand,
                    product.getCountInStock()
            );
            user.getCart().add(newItem);
        }

        userRepository.save(user);
        return ResponseEntity.ok(user.getCart());
    }

    @PostMapping("/remove")
    public ResponseEntity<List<CartItem>> removeFromCart(@RequestBody Map<String, String> payload, HttpSession session) {
        User user = getAuthenticatedUser(session);
        String productId = payload.get("productId");
        user.getCart().removeIf(item -> item.getProductId().equals(productId));
        userRepository.save(user);
        return ResponseEntity.ok(user.getCart());
    }

    // --- NEW ENDPOINT for updating quantity ---
    @PostMapping("/update")
    public ResponseEntity<List<CartItem>> updateCartQuantity(@RequestBody UpdateCartRequest request, HttpSession session) {
        User user = getAuthenticatedUser(session);
        Optional<CartItem> itemToUpdate = user.getCart().stream()
                .filter(item -> item.getProductId().equals(request.productId()))
                .findFirst();

        if (itemToUpdate.isPresent()) {
            if (request.quantity() <= 0) {
                // If new quantity is 0 or less, remove the item
                user.getCart().remove(itemToUpdate.get());
            } else {
                // Otherwise, update the quantity
                itemToUpdate.get().setQuantity(request.quantity());
            }
            userRepository.save(user);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found in cart");
        }
        return ResponseEntity.ok(user.getCart());
    }
}

