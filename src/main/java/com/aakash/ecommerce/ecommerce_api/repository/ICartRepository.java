package com.aakash.ecommerce.ecommerce_api.repository;

import com.aakash.ecommerce.ecommerce_api.model.Cart;
import com.aakash.ecommerce.ecommerce_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ICartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
