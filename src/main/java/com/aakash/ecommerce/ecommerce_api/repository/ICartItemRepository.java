package com.aakash.ecommerce.ecommerce_api.repository;

import com.aakash.ecommerce.ecommerce_api.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICartItemRepository extends JpaRepository<CartItem, Long> {}