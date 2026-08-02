package com.aakash.ecommerce.ecommerce_api.service;

import com.aakash.ecommerce.ecommerce_api.dto.CartItemRequest;
import com.aakash.ecommerce.ecommerce_api.dto.OrderItemResponse;
import com.aakash.ecommerce.ecommerce_api.dto.OrderRequest;
import com.aakash.ecommerce.ecommerce_api.dto.OrderResponse;
import com.aakash.ecommerce.ecommerce_api.model.Order;
import com.aakash.ecommerce.ecommerce_api.model.OrderItem;
import com.aakash.ecommerce.ecommerce_api.model.Product;
import com.aakash.ecommerce.ecommerce_api.model.User;
import com.aakash.ecommerce.ecommerce_api.repository.IOrderRepository;
import com.aakash.ecommerce.ecommerce_api.repository.IProductRepository;
import com.aakash.ecommerce.ecommerce_api.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private IOrderRepository orderRepository;

    public OrderResponse placeOrder(String username, OrderRequest orderRequest) {
        User user = userRepository.findByUsername(username);

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");

        double totalPrice = 0.0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItemRequest item : orderRequest.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(item.getQuantity());
            orderItem.setPrice(product.getPrice() * item.getQuantity());

            totalPrice += orderItem.getPrice();
            orderItems.add(orderItem);
        }

        order.setItems(orderItems);
        order.setTotalPrice(totalPrice);

        orderRepository.save(order);

        return mapToResponse(order);
    }

    private OrderResponse mapToResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrderId());
        response.setUsername(order.getUser().getUsername());
        response.setTotalPrice(order.getTotalPrice());
        response.setStatus(order.getStatus());
        response.setOrderDate(order.getOrderDate());

        List<OrderItemResponse> itemResponses = order.getItems().stream().map(oi -> {
            OrderItemResponse res = new OrderItemResponse();
            res.setProductId(oi.getProduct().getProductId());
            res.setProductName(oi.getProduct().getProductName());
            res.setQuantity(oi.getQuantity());
            res.setPrice(oi.getPrice());
            return res;
        }).toList();

        response.setItems(itemResponses);

        return response;
    }
}

