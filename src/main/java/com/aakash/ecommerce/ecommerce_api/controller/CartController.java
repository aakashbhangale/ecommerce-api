package com.aakash.ecommerce.ecommerce_api.controller;

import com.aakash.ecommerce.ecommerce_api.dto.CartItemRequest;
import com.aakash.ecommerce.ecommerce_api.dto.CartResponse;
import com.aakash.ecommerce.ecommerce_api.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // View cart
    @GetMapping
    public ResponseEntity<CartResponse> viewCart(Authentication authentication) {
        String username = authentication.getName();
        return ResponseEntity.ok(cartService.viewCart(username));
    }

    // Add item
    @PostMapping("/add")
    public ResponseEntity<CartResponse> addItem(
            Authentication authentication,
            @RequestBody CartItemRequest request) {
        String username = authentication.getName();
        return ResponseEntity.ok(cartService.addItem(username, request));
    }
    // Remove item
    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<CartResponse> removeItem(
            Authentication authentication,
            @PathVariable Long productId) {
        String username = authentication.getName();
        return ResponseEntity.ok(cartService.removeItem(username, productId));
    }
}

