package com.aakash.ecommerce.ecommerce_api.repository;

import com.aakash.ecommerce.ecommerce_api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IOrderRepository extends JpaRepository<Order, Long> {
}
