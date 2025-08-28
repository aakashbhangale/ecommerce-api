package com.aakash.ecommerce.ecommerce_api.service;

import com.aakash.ecommerce.ecommerce_api.dto.CartItemRequest;
import com.aakash.ecommerce.ecommerce_api.dto.CartItemResponse;
import com.aakash.ecommerce.ecommerce_api.dto.CartResponse;
import com.aakash.ecommerce.ecommerce_api.model.Cart;
import com.aakash.ecommerce.ecommerce_api.model.CartItem;
import com.aakash.ecommerce.ecommerce_api.model.Product;
import com.aakash.ecommerce.ecommerce_api.model.User;
import com.aakash.ecommerce.ecommerce_api.repository.ICartRepository;
import com.aakash.ecommerce.ecommerce_api.repository.IProductRepository;
import com.aakash.ecommerce.ecommerce_api.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private ICartRepository cartRepository;

    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private IUserRepository userRepository;

    public CartResponse viewCart(String username) {
        User user = userRepository.findByUsername(username);

        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });

        return mapToCartResponse(cart);
    }

    public CartResponse addItem(String username, CartItemRequest request) {
        User user = userRepository.findByUsername(username);


        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // check if already exists
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getProductId().equals(product.getProductId()))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + request.getQuantity());
        } else {
            CartItem item = new CartItem();
            item.setProduct(product);
            item.setQuantity(request.getQuantity());
            item.setCart(cart);
            cart.getItems().add(item);
        }

        cartRepository.save(cart);
        return mapToCartResponse(cart);
    }

    public CartResponse removeItem(String username, Long productId) {
        User user = userRepository.findByUsername(username);


        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        cart.getItems().removeIf(item -> item.getProduct().getProductId().equals(productId));

        cartRepository.save(cart);
        return mapToCartResponse(cart);
    }

    private CartResponse mapToCartResponse(Cart cart) {
        CartResponse response = new CartResponse();
        List<CartItemResponse> items = new ArrayList<>();
        double total = 0;

        for (CartItem item : cart.getItems()) {
            CartItemResponse cir = new CartItemResponse();
            cir.setProductName(item.getProduct().getProductName());
            cir.setQuantity(item.getQuantity());
            cir.setPrice(item.getProduct().getPrice());
            cir.setTotal(item.getQuantity() * item.getProduct().getPrice());

            total += cir.getTotal();
            items.add(cir);
        }

        response.setItems(items);
        response.setTotalPrice(total);
        return response;
    }
}
