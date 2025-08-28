package com.aakash.ecommerce.ecommerce_api.dto;

import java.util.List;

// For returning cart details
public class CartResponse {
    private List<CartItemResponse> items;
    private double totalPrice;

    public List<CartItemResponse> getItems() {
        return items;
    }

    public void setItems(List<CartItemResponse> items) {
        this.items = items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}